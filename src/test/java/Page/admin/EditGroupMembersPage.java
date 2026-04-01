package Page.admin;

import Page.base.BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

// Page object for Jira Bulk Edit Group Members page
public class EditGroupMembersPage extends BasePage {

    // the input is actually a textarea for adding users
    @FindBy(id = "usersToAssignStr")
    private WebElement addMemberInput;

    private final By addMemberBtn = By.id("add-users-to-selected-groups");

    // add user to the current group
    public void addMember(String username) {
        wait.until(ExpectedConditions.visibilityOf(addMemberInput));
        addMemberInput.clear();
        addMemberInput.sendKeys(username);
        click(addMemberBtn);
        // wait for page to reload after submitting
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("content")));
    }

    // check if a user is shown on this page (after adding, user should appear)
    public boolean isMemberInList(String username) {
        try {
            // after adding, the page shows user in the assigned users section
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//*[contains(text(),'" + username + "')]")));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
