package Page.issue;

import Page.base.BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.testng.AssertJUnit.assertTrue;

public class CreateIssuePage extends BasePage{
    private final By summaryInputLocator = By.xpath("//input[@id='summary']");
    private final By priorityDropdownLocator = By.xpath("//input[@id='priority-field']");
    private final By highPriorityOptionLocator = By.xpath("//a[starts-with(@id,'high-')]");
    private final By createButtonLocator = By.xpath("//input[@id='create-issue-submit']");
    private final By successMessageLocator = By.xpath("//div[contains(@class,'aui-message-success') and contains(.,'successfully created')]");

    public void fillSummary(String summary) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(summaryInputLocator)).sendKeys(summary);
    }

    public void clickPriorityDropDown(){
        wait.until(ExpectedConditions.elementToBeClickable(priorityDropdownLocator)).click();
    }

    public void clickHighPriority() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(highPriorityOptionLocator)).click();
    }

    public void clickCreate() {
        wait.until(ExpectedConditions.elementToBeClickable(createButtonLocator)).click();
    }

    public void assertSuccess(){
        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(successMessageLocator)).isDisplayed());
    }
}
