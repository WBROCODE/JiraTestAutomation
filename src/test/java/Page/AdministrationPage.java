package Page;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AdministrationPage extends BasePage{
    @FindBy(xpath = "//h1[normalize-space()='Administration']")
    private WebElement header;

    @FindBy(id = "project_role_browser")
    private WebElement projectRolesBtn;

    public String getHeader(){
        wait.until(ExpectedConditions.visibilityOf(header));
        return header.getText();
    }

    public void accessProjectRolesPage(){
        projectRolesBtn.click();
    }
}
