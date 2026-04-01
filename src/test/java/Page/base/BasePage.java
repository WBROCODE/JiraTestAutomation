package Page.base;

import Page.common.NavBar;

import Driver.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BasePage {
    protected static final long POP_WAIT_MS = 2;
    protected final WebDriver driver;
    protected final WebDriverWait wait;
    public final NavBar navBar;
    private static final By GOT_IT_BUTTON = By.xpath("//button[contains(text(),'Got it')]");
    private static final By CLOSE_BUTTON = By.xpath("//button[@class= 'aui-close-button']");

    public void dismissDialogs() {
        clickIfPresent(GOT_IT_BUTTON);
        clickIfPresent(CLOSE_BUTTON);
    }

    private void clickIfPresent(By locator) {
        try {
            new WebDriverWait(driver, POP_WAIT_MS)
                    .until(ExpectedConditions.elementToBeClickable(locator))
                    .click();
        } catch (TimeoutException ignored) {
        }
    }


    protected BasePage() {
        this.driver = DriverFactory.getDriver();
        this.wait = new WebDriverWait(driver, 10);
        this.navBar = new NavBar(driver);
        PageFactory.initElements(driver, this);
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void type(By locator, String value) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(value);
    }
}
