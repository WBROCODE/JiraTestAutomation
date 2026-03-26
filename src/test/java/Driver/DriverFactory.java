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
//            String arch = System.getProperty("chromeArchitecture");
            // for mac user, don't set this
            // set this in the jenkins steps.

            String defaultDrive = System.getProperty("defaultDriver");
            System.out.println(driverVersion + " chrome driver version");
            WebDriverManager wdm = WebDriverManager.chromedriver();

            // Apply explicit driver version and CPU architecture only when the run provides overrides.
            // these properties are set in the jenkins build step
            // for mac arm architecture, use the following in jenkins step. The version must be full for arm architecture.
            // mvn clean test -Dcucumber.filter.tags="${TAG}" -DbaseUrl=http://jira:8080 -DchromeDriverVersion=146.0.7680.153 -DchromeArchitecture=ARM64

            if (driverVersion != null && !driverVersion.isEmpty()) {
                wdm.driverVersion(driverVersion);
            }

//            if (arch != null && !arch.isEmpty()) {
//                wdm.architecture(Architecture.valueOf(arch));
//            }
            ChromeOptions options = new ChromeOptions();

            // Use WebDriverManager for local (Mac/Windows), and fixed path for Jenkins/Linux
            String os = System.getProperty("os.name").toLowerCase();
            if (defaultDrive == null){
                defaultDrive = "false";
            }

            // run this block when defaultDrive is exactly the string "true"
            // if you want to use WebDriverManager, you must set this in build step in Jenkins
            wdm.setup();
            if(!defaultDrive.equals("true")) {
                if (os.contains("mac") || os.contains("win")) {
                    wdm.setup();
                } else {
                    // your docker image must have correct versions of drivers installed for the following code to work.
                    // choose the correct driver depending on your mac architecture.
                    // the following paths are typical paths for the drivers in a Docker container
                    // but verify if these paths don't work for you.
                    System.setProperty("webdriver.chrome.driver", "/usr/bin/chromedriver");
                    options.setBinary("/usr/bin/chromium");
                }
            }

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
}
