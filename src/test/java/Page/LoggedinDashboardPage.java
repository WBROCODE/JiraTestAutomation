package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoggedinDashboardPage extends BasePage {
    private By locator = this.navBar.getNavbarLocator("avatar");
    private WebElement avatar;

    public boolean isAvatarDisplayed() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        avatar = driver.findElement(locator);
        return avatar.isDisplayed();
    }
}
