package Page;

import org.openqa.selenium.By;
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

    @FindBy(xpath = "//table[@data-testid='project-roles--table']//span[normalize-space()='test']")
    private WebElement tableUser;

    @FindBy(xpath = "//table[@data-testid='project-roles--table']//span[normalize-space()='Team Lead']")
    private WebElement tableRole;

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

    public String getNameFromTable(){
        return tableUser.getText();
    }

    public String getRoleFromTable(){
        return tableRole.getText();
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
