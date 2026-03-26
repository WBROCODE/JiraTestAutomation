package Driver;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.github.bonigarcia.wdm.config.Architecture;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class DriverFactory {
    private static final ThreadLocal<WebDriver> driverLocal = new ThreadLocal<>();

    public static WebDriver getDriver() {
        if (driverLocal.get() == null) {
            WebDriver webDriver;
            String driverVersion = System.getProperty("chromeDriverVersion");
            String arch = System.getProperty("chromeArchitecture");
            String defaultDrive = System.getProperty("defaultDriver");
            System.out.println(driverVersion + " chrome driver version");
            WebDriverManager wdm = WebDriverManager.chromedriver();

            if (driverVersion != null && !driverVersion.isEmpty()) {
                wdm.driverVersion(driverVersion);
            }

            if (arch != null && !arch.isEmpty()) {
                wdm.architecture(Architecture.valueOf(arch));
            }

            wdm.setup();
            String os = System.getProperty("os.name").toLowerCase();
            ChromeOptions options = new ChromeOptions();
            // Use WebDriverManager for local (Mac/Windows), and fixed path for Jenkins/Linux
            if (defaultDrive == null){
                defaultDrive = "false";
            }
            if(!defaultDrive.equals("true")) {
                if (os.contains("mac") || os.contains("win")) {
                    WebDriverManager.chromedriver().setup();
                } else {
                    System.setProperty("webdriver.chrome.driver", "/usr/bin/chromedriver");
                    options.setBinary("/usr/bin/chromium");
                }
            }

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
            webDriver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);
            driverLocal.set(webDriver);
        }
        return driverLocal.get();
    }

    public static void teardown() {
        if (driverLocal.get() != null) {
            driverLocal.get().quit();
            driverLocal.remove();
        }
    }
}