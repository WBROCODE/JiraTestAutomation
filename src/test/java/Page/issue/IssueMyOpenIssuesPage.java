package Page.issue;

import Page.base.BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

public class IssueMyOpenIssuesPage extends BasePage {

    public void checkIssueExists(String issueSummary) {
        WebElement issue = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//span[contains(text(),'" + issueSummary + "')]")
                )
        );
        Assert.assertTrue(issue.isDisplayed(), "Expected visible issue summary: " + issueSummary);
    }

}
