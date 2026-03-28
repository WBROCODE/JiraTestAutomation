package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.testng.AssertJUnit.assertTrue;

public class IssueEditPage extends BasePage {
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
                ExpectedConditions.elementToBeClickable(By.xpath(" //div[@id = 'assignee-single-select']/span"))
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
        WebElement assigneeInputBox = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(" //input[@id='assignee-field']"))
        );
        assigneeInputBox.click();
        assigneeInputBox.sendKeys(Keys.BACK_SPACE);
        assigneeInputBox.sendKeys(username);
    }


    // the item is only clickable through keyboard simulation.
    // direct click() just don't work.
    public void clickTheAssignee(String username){
        By assigneeInputLocator = By.xpath(" //input[@id='assignee-field']");
        String assigneeXpath = "//div[@id='assignee-suggestions']//a[contains(normalize-space(),'" + username + "')]";
        By assigneeLocator = By.xpath(assigneeXpath);
        WebElement assigneeInputBox = wait.until(
                ExpectedConditions.elementToBeClickable(assigneeInputLocator)
        );
        wait.until(ExpectedConditions.visibilityOfElementLocated(assigneeLocator));
        assigneeInputBox.click();
        assigneeInputBox.sendKeys(Keys.ARROW_DOWN);
        assigneeInputBox.sendKeys(Keys.ENTER);
    }

    public void typeLinkedIssue(String linkedissue){
        WebElement linkedissueInputBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea[@id='issuelinks-issues-textarea']"))
        );
        linkedissueInputBox.click();
        linkedissueInputBox.sendKeys(linkedissue);
        linkedissueInputBox.sendKeys(Keys.ENTER);
    }
}
