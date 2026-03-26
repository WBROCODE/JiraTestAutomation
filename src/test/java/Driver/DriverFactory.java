package Driver;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.github.bonigarcia.wdm.config.Architecture;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class DriverFactory {
    private static final ThreadLocal<WebDriver> driverLocal = new ThreadLocal<>();

    public static WebDriver getDriver() {
        if (driverLocal.get() == null) {
            WebDriver webDriver;
            // Optional system properties allow CI or local runs to pin a specific driver build.
            String driverVersion = System.getProperty("chromeDriverVersion");
            String arch = System.getProperty("chromeArchitecture");
            System.out.println(driverVersion + " chrome driver version");
            WebDriverManager wdm = WebDriverManager.chromedriver();

            // Apply explicit driver version and CPU architecture only when the run provides overrides.
            // these properties are set in the jenkins build step
            // for mac arm architecture, use the following in jenkins step. The version must be full for arm architecture.
            // mvn clean test -Dcucumber.filter.tags="${TAG}" -DbaseUrl=http://jira:8080 -DchromeDriverVersion=146.0.7680.153 -DchromeArchitecture=ARM64

            if (driverVersion != null && !driverVersion.isEmpty()) {
                wdm.driverVersion(driverVersion);
            }

            Architecture resolvedArchitecture = resolveArchitecture(arch);
            if (resolvedArchitecture != null) {
                wdm.architecture(resolvedArchitecture);
            }

            wdm.setup();
            ChromeOptions options = new ChromeOptions();
            // Shared headless browser configuration for deterministic test runs.
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--window-size=1920,1080");
            Map<String, Object> prefs = new HashMap<>();
            prefs.put("profile.password_manager_leak_detection", false);
            options.setExperimentalOption("prefs", prefs);
            options.setAcceptInsecureCerts(true);
            webDriver = new ChromeDriver(options);
            // Project-wide implicit wait used by Selenium element lookups unless overridden.
            webDriver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);
            driverLocal.set(webDriver);
        }
        return driverLocal.get();
    }

    public static void teardown() {
        if (driverLocal.get() != null) {
            // Clean up the browser for this thread and remove the cached instance.
            driverLocal.get().quit();
            driverLocal.remove();
        }
    }

    private static Architecture resolveArchitecture(String arch) {
        if (arch != null && !arch.isEmpty()) {
            return Architecture.valueOf(arch.trim().toUpperCase(Locale.ROOT));
        }
        //System.getProperty("os.arch") is provided by the JVM automatically from the machine/container you run on.
        //The JVM inside the Linux container sees the container’s CPU architecture as exposed by the host/runtime, and os.arch reflects that.
        String osArch = System.getProperty("os.arch", "").toLowerCase(Locale.ROOT);
        if (osArch.contains("aarch64") || osArch.contains("arm64")) {
            return Architecture.ARM64;
        }

        return null;
    }
}
