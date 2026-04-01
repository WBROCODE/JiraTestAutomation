package Page.common;

import Page.base.BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoggedinDashboardPage extends BasePage {
    private By locator = this.navBar.getNavbarLocator("avatar");
    private WebElement avatar;

    @FindBy(xpath = "//a[@id='admin_menu']//span[contains(normalize-space(), 'Administration')]")
    private WebElement adminBtn;

    @FindBy(id = "admin_system_menu")
    private WebElement adminSystemBtn;

    public boolean isAvatarDisplayed() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        avatar = driver.findElement(locator);
        return avatar.isDisplayed();
    }

    public void clickAdminBtn(){
        adminBtn.click();
    }

    public void clickAdminSystemBtn(){
        adminSystemBtn.click();
    }
}
