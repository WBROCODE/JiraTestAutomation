package Page.admin;

import Page.base.BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class PermissionSchemePage extends BasePage{
    AdministratorAccessPage administratorAccessPage = new AdministratorAccessPage();

    @FindBy(xpath = "//h2[normalize-space='Permission schemes']")
    private WebElement header;

    @FindBy(id = "add_permissions_scheme")
    private WebElement addPsBtn;

    @FindBy(id = "add-permissions-scheme-newSchemeName")
    private WebElement schemeNameInput;

    @FindBy(id = "add-permissions-scheme-submit")
    private WebElement schemeAddBtn;

    @FindBy(xpath = "//div[@class='aui-page-header']//button[normalize-space()='Grant permission']")
    private WebElement startGrantPermissionBtn;

    @FindBy(xpath = "//label[@for='projectrole-security-type' and normalize-space()='Project Role']")
    private WebElement roleRadioBtn;

    @FindBy(id = "projectrole-field")
    private WebElement grantToRoleFieldInput;

    @FindBy(id = "s2id_permission-target-select")
    private WebElement permissionInput;

    @FindBy(id = "grant-permission-dialog-grant-button")
    private WebElement grantPermissionBtn;

    public void getPage(){
        String baseUrl = System.getProperty("baseUrl", "http://localhost:8080");
        driver.get(baseUrl + "/secure/admin/ViewPermissionSchemes.jspa");
        administratorAccessPage.handleIfPresent("test");
    }

    public void addNewScheme(String schemeName){
        wait.until(ExpectedConditions.elementToBeClickable(addPsBtn)).click();
        wait.until(ExpectedConditions.visibilityOf(schemeNameInput)).sendKeys(schemeName);
        schemeAddBtn.click();
    }

    public void changeSchemePermission(String schemeName, String permission, String role){
        wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath(
                "//table[@id='permission_schemes_table']//" +
                        "tr[td//a[normalize-space()='" + schemeName + "']]//a[normalize-space()='Permissions']")))).click();
        wait.until(ExpectedConditions.elementToBeClickable(startGrantPermissionBtn)).click();
        wait.until(ExpectedConditions.elementToBeClickable(roleRadioBtn)).click();
        wait.until(ExpectedConditions.elementToBeClickable(grantToRoleFieldInput)).click();
        grantToRoleFieldInput.sendKeys(Keys.CONTROL + "a");
        grantToRoleFieldInput.sendKeys(Keys.DELETE);
        grantToRoleFieldInput.sendKeys(role);
        permissionInput.click();
        wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("//div[@id='select2-drop']//div[@role='option' and contains(normalize-space(), '" + permission + "')]")))).click();
        //driver.findElement(By.xpath("//select[@id='permission-target-select']//option[normalize-space()='" + permission + "']")).click();
        grantPermissionBtn.click();
    }

    public boolean verifyResult(String permission, String role){
        return wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath(
                "//tr[.//p[@class='title' and normalize-space()='" + permission + "']]" +
                        "//dt[normalize-space()='Project Role']/following-sibling::dd[normalize-space()='" + role + "']")))).isDisplayed();
    }

}
