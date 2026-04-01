package Page.common;

import Page.base.BasePage;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DefaultDashboardPage extends BasePage{
    @FindBy(css = "#user-options a.login-link")
    private WebElement loginBtn;

    public void clickLoginBtn(){
        wait.until(ExpectedConditions.visibilityOf(loginBtn));
        loginBtn.click();
    }
}
