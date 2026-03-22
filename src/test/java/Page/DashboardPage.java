package Page;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DashboardPage extends BasePage{
    @FindBy(xpath = "//div[@class='aui-page-header-main']//h1[text()='System Dashboard']")
    private WebElement dashboardText;

    public String getDashboardText(){
        wait.until(ExpectedConditions.visibilityOf(dashboardText));

        return dashboardText.getText();
    }
}
