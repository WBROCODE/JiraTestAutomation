package Page;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoggedinDashboardPage extends BasePage{
    @FindBy(css = "span.aui-avatar-inner img")
    private WebElement avatar;

    public boolean isAvatarDisplayed(){
        wait.until(ExpectedConditions.visibilityOf(avatar));
        return avatar.isDisplayed();
    }
}
