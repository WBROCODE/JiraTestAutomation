package Page.admin;

import Page.base.BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProjectRolePage extends BasePage{
    private AdministratorAccessPage administratorAccessPage = new AdministratorAccessPage();

    @FindBy(xpath = "//h3[normalize-space()='Project Role Browser']")
    private WebElement header;

    @FindBy(name = "name")
    private WebElement nameInput;

    @FindBy(name = "description")
    private WebElement descriptionInput;

    @FindBy(id = "role_submit")
    private WebElement addRoleBtn;

    @FindBy(id = "login-form-authenticatePassword")
    private WebElement passwordInput;

    @FindBy(id = "login-form-submit")
    private WebElement confirmBtn;

    public String getHeader(){
        wait.until(ExpectedConditions.visibilityOf(header));
        return header.getText();
    }

    public void setNameInput(String name){
        nameInput.sendKeys(name);
    }

    public void setDescriptionInput(String description) {
        descriptionInput.sendKeys(description);
    }

    public void clickAddRoleButton(){
        addRoleBtn.click();
    }

    public void getPage(){
        String baseUrl = System.getProperty("baseUrl", "http://localhost:8080");
        driver.get(baseUrl + "/secure/project/ViewProjectRoles.jspa");
        administratorAccessPage.handleIfPresent("test");
    }

    public boolean isRolePresent(String roleName){
        wait.until(ExpectedConditions.visibilityOf(header));
        String xpath = "//table[@id='project_roles']//td[normalize-space()='" + roleName + "']";
        return driver.findElement(By.xpath(xpath)).isDisplayed();
    }
}
