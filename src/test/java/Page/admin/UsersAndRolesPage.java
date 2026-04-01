package Page.admin;

import Page.base.BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;


public class UsersAndRolesPage extends BasePage{
    @FindBy(xpath = "//button[@data-testid='user-roles_add-users']")
    private WebElement addUsersToRoleBtn;

    @FindBy(id = "react-select-2-input")
    private WebElement userSearchInput;

    @FindBy(xpath = "//div[contains(@class,'-placeholder') and text()='Choose a role']/following-sibling::div//input")
    private WebElement roleMenu;

    @FindBy(xpath = "//button[@form='ADD_USER_OR_GROUP_FORM']//span[normalize-space()='Add']")
    private WebElement addBtn;

    @FindBy(xpath = "//button[@data-testid='user-roles_roles-filter--trigger']")
    private WebElement rolesDropBtn;


    public void clickRolesDropBtn(){
        wait.until(ExpectedConditions.elementToBeClickable(rolesDropBtn)).click();
    }

    public void selectFilterRole(String role){
        wait.until(ExpectedConditions.visibilityOf(
                driver.findElement(By.xpath("//span[@data-item-title='true' and contains(normalize-space(), '" + role + "')]")))).click();
    }

    public String getNameFromFilterResult(String username){
        return wait.until(ExpectedConditions.visibilityOf(
                driver.findElement(By.xpath("//table[@data-testid='project-roles--table']//span[normalize-space()='" + username + "']")))).getText();
    }

    public void getPage(){
        String baseUrl = System.getProperty("baseUrl", "http://localhost:8080");
        driver.get(baseUrl + "/plugins/servlet/project-config/SAM/roles");
    }

    public void clickAddUserToRoleBtn(){
        wait.until(ExpectedConditions.elementToBeClickable(addUsersToRoleBtn));
        addUsersToRoleBtn.click();
    }

    public void setName(String input, String autoCompleteName){
        userSearchInput.sendKeys(input);
        WebElement name = driver.findElement(By.xpath("//div[@role='option' and normalize-space()='" + autoCompleteName + "']"));
        wait.until(ExpectedConditions.visibilityOf(name)).click();
    }

    public void setRole(String role){
        roleMenu.click();
        driver.findElement(By.xpath("//div[@role='option' and normalize-space()='" + role + "']")).click();
    }

    public void clickAddBtn(){
        addBtn.click();
    }

    public boolean isUserWithRolePresent(String username, String roleName) {
        try {
            WebElement row = driver.findElement(By.xpath(
                    "//table[@data-testid='project-roles--table']//tr[.//span[normalize-space()='" + username + "']]"
            ));
            WebElement roleCell = row.findElement(By.xpath(".//span[normalize-space()='" + roleName + "']"));
            return roleCell.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    private void closeAllPopups() {
        List<WebElement> popups = driver.findElements(By.cssSelector(".aui-flag .aui-close-button"));
        while (!popups.isEmpty()) {
            for (WebElement popup : popups) {
                try {
                    if (popup.isDisplayed()) {
                        popup.click();
                    }
                } catch (Exception e) {
                }
            }
            popups = driver.findElements(By.cssSelector(".aui-flag .aui-close-button"));
        }
    }
}
