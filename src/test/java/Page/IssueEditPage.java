package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.testng.AssertJUnit.assertTrue;

public class IssueEditPage extends BasePage {
    private static final long PRE_ASSIGNEE_CLICK_PAUSE_MS = 30000;
    private static final long ASSIGNEE_SELECTION_PAUSE_MS = 5000;
    private static final By ASSIGNEE_INPUT = By.xpath("//input[@id='assignee-field']");
    private static final By ASSIGNEE_DROPDOWN = By.xpath("//div[@id = 'assignee-single-select']/span");
    private static final By GOT_IT_BUTTON = By.xpath("//button[contains(text(),'Got it')]");
    private static final By CLOSE_BUTTON = By.xpath("//button[@class= 'aui-close-button']");

    public void clickLinkedIssues(){
        WebElement dropdown = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//select[@id='issuelinks-linktype']"))
        );
        dropdown.click();

    }

    public void clickLinkTypeByText(String text) {
        WebElement option = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//option[normalize-space()='" + text + "']")
                )
        );
        option.click();
    }

    public void clickTheArrowOnIssueField(){
        WebElement option = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(" //div[@id = 'issuelinks-issues-multi-select']/span"))
        );
        option.click();
    }

    public void chooseIssue(String text){
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//ul[@id='history-search']//a[contains(text(),'" + text + "')]")
                )
        ).click();
    }


    public void clickAssigneeArrow(){
        wait.until(
                ExpectedConditions.elementToBeClickable(ASSIGNEE_DROPDOWN)
        ).click();
    }



    // click the update button
    public void clickUpdate(){
        wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(" //input[@id='edit-issue-submit']"))
        ).click();
    }

    // check if the update is successful
    public void confirmUpdate(){
        WebElement successMessage = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(" //div[@id='aui-flag-container']"))
        );
        assertTrue(successMessage.isDisplayed());
    }


    // type into the Assignee field.
    public void typeAssignee(String username){
        // remove the two dialogs in the upper right corner first.
        // They seem to interfere the selection of the assignee from the suggestion pulldown table.

        dismissAssigneeBlockers();
        WebElement assigneeInputBox = wait.until(ExpectedConditions.elementToBeClickable(ASSIGNEE_INPUT));
        // delete the current content in the inputbox
        assigneeInputBox.click();
        assigneeInputBox.sendKeys(Keys.DELETE);
        assigneeInputBox.sendKeys(username);
    }

    // most tricky part!
    public void clickTheAssignee(String username){
        String assigneeXpath = "//div[@id='assignee-suggestions']//a[contains(normalize-space(),'" + username + "')]";
        By assigneeLocator = By.xpath(assigneeXpath);
        wait.until(ExpectedConditions.elementToBeClickable(assigneeLocator));

        // Even though refreshed returns the most fresh web element, it still can become stable between
        // the return of the element and the click. that's why we need the loop to try several times.
        for (int attempt = 0; attempt < 3; attempt++) {
            try {
                wait.until(
                        ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(assigneeLocator))
                ).click();
                return;
            } catch (StaleElementReferenceException ignored) {}
        }
    }


    private void dismissAssigneeBlockers() {
        wait.until(ExpectedConditions.elementToBeClickable(GOT_IT_BUTTON)).click();
        wait.until(ExpectedConditions.elementToBeClickable(CLOSE_BUTTON)).click();
    }



}
