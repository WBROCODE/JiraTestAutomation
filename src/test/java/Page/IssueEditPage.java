package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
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

    public void chooseAssignee(String username){
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//ul[@id ='suggestions']//a[contains(text(),'" + username + "')]")
                )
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
    //input[@id='assignee-field']

    public void typeAssignee(String username){
        dismissAssigneeBlockers();
        WebElement assigneeInputBox = wait.until(ExpectedConditions.elementToBeClickable(ASSIGNEE_INPUT));
        assigneeInputBox.click();
        assigneeInputBox.sendKeys(Keys.chord(Keys.COMMAND, "a"));
        assigneeInputBox.sendKeys(Keys.DELETE);
        assigneeInputBox.sendKeys(username);
        wait.until(ExpectedConditions.attributeToBe(ASSIGNEE_INPUT, "value", username));
    }


    // the item is only clickable through keyboard simulation.
    // direct click() just don't work.
    public void clickTheAssignee(String username){
        String assigneeXpath = "//div[@id='assignee-suggestions']//a[contains(normalize-space(),'" + username + "')]";
        By assigneeLocator = By.xpath(assigneeXpath);
        wait.until(ExpectedConditions.presenceOfElementLocated(assigneeLocator));

        for (int attempt = 0; attempt < 3; attempt++) {
            try {
                clickAssigneeSuggestion(assigneeLocator);
                pauseForObservation(ASSIGNEE_SELECTION_PAUSE_MS);
                return;
            } catch (StaleElementReferenceException | ElementClickInterceptedException ignored) {

            }
        }

        clickAssigneeSuggestion(assigneeLocator);
        pauseForObservation(ASSIGNEE_SELECTION_PAUSE_MS);
    }

    private void clickAssigneeSuggestion(By assigneeLocator) {
        WebElement assigneeSuggestion = wait.until(
                ExpectedConditions.refreshed(ExpectedConditions.presenceOfElementLocated(assigneeLocator))
        );
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});",
                assigneeSuggestion
        );

        try {
            assigneeSuggestion = wait.until(
                    ExpectedConditions.refreshed(ExpectedConditions.presenceOfElementLocated(assigneeLocator))
            );
            assigneeSuggestion.click();
        } catch (ElementClickInterceptedException e) {
            dismissAssigneeBlockers();
            assigneeSuggestion = wait.until(
                    ExpectedConditions.refreshed(ExpectedConditions.presenceOfElementLocated(assigneeLocator))
            );
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", assigneeSuggestion);
        }
    }

    private void dismissAssigneeBlockers() {
        clickIfVisible(GOT_IT_BUTTON);
        clickIfVisible(CLOSE_BUTTON);
    }

    private void clickIfVisible(By locator) {
        try {
            WebElement element = driver.findElement(locator);
            if (element.isDisplayed()) {
                element.click();
            }
        } catch (Exception ignored) {
        }
    }

    private void pauseForObservation(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted while waiting for assignee UI to stabilize", e);
        }
    }
}
