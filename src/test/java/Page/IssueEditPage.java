package Page;

import org.openqa.selenium.By;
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

    public void chooseTestUserAsAssignee(){
        wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(" //ul[@id ='suggestions']//a[contains(text(),'test')]"))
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











}
