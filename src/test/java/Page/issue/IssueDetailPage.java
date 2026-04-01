package Page.issue;

import Page.base.BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

// Page object for viewing issues in Jira
public class IssueDetailPage extends BasePage {

    private final By issueKey = By.id("key-val");
    private final By assignee = By.id("assignee-val");
    private final By edit = By.xpath("//span[contains(text(),'Edit')]");

    // locators for adding, deleting and editing a comment
    private final By addComment = By.xpath("//span[contains(text(),'Add a comment...')]");
    private final By commentEditorFrame = By.xpath("//iframe");
    private final By commentEditorBody = By.xpath("//body[@id='tinymce']");
    private final By addCommentSubmit = By.id("issue-comment-add-submit");
    private final By editCommentSubmit = By.id("comment-edit-submit");

    private By editCommentByText(String commentText) {
        return By.xpath("//p[normalize-space()='" + commentText + "']" +
                "/ancestor::div[contains(@class,'action-body')]" +
                "/following-sibling::div//a[contains(@id,'edit_comment')]");
    }

    private By deleteCommentByText(String commentText) {
        return By.xpath("//p[normalize-space()='" + commentText + "']" +
                "/ancestor::div[contains(@class,'action-body')]" +
                "/following-sibling::div//a[contains(@id,'delete_comment')]");
    }

    private By commentByText(String commentText) {
        return By.xpath("//p[normalize-space()='" + commentText + "']");
    }

    // navigate to a specific issue
    public void navigateTo(String issueKeyStr) {
        String baseUrl = System.getProperty("baseUrl", "http://localhost:8080");
        driver.get(baseUrl + "/browse/" + issueKeyStr);
        wait.until(ExpectedConditions.visibilityOfElementLocated(issueKey));
    }

    // confirm the page is correct
    public String getDisplayedIssueKey() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(issueKey)).getText();
    }

    public String getDisplayedAssignee() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(assignee)).getText();
    }

    // click the edit button
    public void clickEdit(){
        // first dismiss the dialogs
        dismissDialogs();
        wait.until(ExpectedConditions.visibilityOfElementLocated(edit)).click();
    }

    public void addComment(String comment) {
        click(addComment);
        typeCommentInEditor(comment);
        click(addCommentSubmit);
    }

    public void editComment(String existingComment, String updatedComment) {
        clickEditComment(existingComment);
        typeCommentInEditor(updatedComment);
        click(editCommentSubmit);
    }

    public void clickEditComment(String commentText) {
        click(editCommentByText(commentText));
    }

    public void deleteComment(String commentText) {
        click(deleteCommentByText(commentText));
    }

    public boolean isCommentDisplayed(String commentText) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(commentByText(commentText)));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isCommentNotDisplayed(String commentText) {
        try {
            return wait.until(ExpectedConditions.invisibilityOfElementLocated(commentByText(commentText)));
        } catch (Exception e) {
            return true;
        }
    }

    private void typeCommentInEditor(String comment) {
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(commentEditorFrame));
        WebElement editorBody = wait.until(ExpectedConditions.visibilityOfElementLocated(commentEditorBody));
        editorBody.clear();
        editorBody.sendKeys(comment);
        driver.switchTo().defaultContent();
    }

}
