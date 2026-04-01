package Page.admin;

import Page.base.BasePage;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AdministrationPage extends BasePage{
    @FindBy(id = "project_role_browser")
    private WebElement projectRolesBtn;

    public void accessProjectRolesPage(){
        wait.until(ExpectedConditions.visibilityOf(projectRolesBtn));
        projectRolesBtn.click();
    }
}
