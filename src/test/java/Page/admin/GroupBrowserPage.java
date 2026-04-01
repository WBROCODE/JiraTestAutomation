package Page.admin;

import Page.base.BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

// Page object for Jira Group Browser (/secure/admin/GroupBrowser.jspa)
public class GroupBrowserPage extends BasePage {

    // WebSudo auth - Jira asks password again when entering admin pages
    @FindBy(id = "login-form-authenticatePassword")
    private WebElement webSudoPasswordInput;

    private final By webSudoSubmitBtn = By.id("login-form-submit");
    private final By webSudoForm = By.name("webSudoPassword");

    // Add group form
    @FindBy(name = "addName")
    private WebElement groupNameInput;

    private final By addGroupBtn = By.name("add_group");

    // Group table
    private final By groupTable = By.id("group_browser_table");

    // navigate to Group Browser page
    public void navigateTo() {
        String baseUrl = System.getProperty("baseUrl", "http://localhost:8080");
        driver.get(baseUrl + "/secure/admin/GroupBrowser.jspa");
    }

    // handle WebSudo if it shows up (Jira asks password again for admin pages)
    public void handleWebSudo(String password) {
        try {
            if (driver.findElements(webSudoForm).size() > 0) {
                wait.until(ExpectedConditions.visibilityOf(webSudoPasswordInput));
                webSudoPasswordInput.clear();
                webSudoPasswordInput.sendKeys(password);
                click(webSudoSubmitBtn);
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("content")));
            }
        } catch (Exception e) {
            // WebSudo not shown, just continue
        }
    }

    // create a new group
    public void createGroup(String groupName) {
        wait.until(ExpectedConditions.visibilityOf(groupNameInput));
        groupNameInput.clear();
        groupNameInput.sendKeys(groupName);
        click(addGroupBtn);
        // wait for page to reload after form submit
        wait.until(ExpectedConditions.visibilityOfElementLocated(groupTable));
    }

    // check if group name exists in the table
    public boolean isGroupInTable(String groupName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(groupTable));
        List<WebElement> groupLinks = driver.findElements(
                By.xpath("//table[@id='group_browser_table']//td//a[contains(text(),'" + groupName + "')]"));
        return !groupLinks.isEmpty();
    }

    // click "Edit members" for a specific group using the link id pattern
    public void clickEditMembers(String groupName) {
        By editLink = By.id("edit_members_of_" + groupName);
        click(editLink);
    }

    // click the member count link for a group (links to UserBrowser filtered by group)
    public void clickMemberCount(String groupName) {
        By countLink = By.xpath("//table[@id='group_browser_table']//tr[.//a[contains(text(),'" + groupName + "')]]" +
                "//a[contains(@href,'UserBrowser')]");
        click(countLink);
    }

    public void searchFor(String groupKey) {
        driver.findElement(By.xpath("//input[@name='nameFilter']")).sendKeys(groupKey);
        driver.findElement(By.id("groups-filter-submit")).click();
    }
}
