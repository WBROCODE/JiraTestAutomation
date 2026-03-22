package Page;

import Driver.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
    protected WebDriver webDriver;
    protected WebDriverWait wait;

    public BasePage(){
        this.webDriver = DriverFactory.getDriver();
        this.wait = new WebDriverWait(webDriver, 20);
        PageFactory.initElements(webDriver, this);
    }

}
