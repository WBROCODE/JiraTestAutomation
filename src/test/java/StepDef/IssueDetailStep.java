package StepDef;

import Page.IssueDetailPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;

import static org.testng.Assert.assertEquals;

public class IssueDetailStep {
    private final IssueDetailPage issueDetailPage = new IssueDetailPage();

    @Given("I visit the issue browse page for issue {string}")
    public void visitIssueBrowsePageForIssue(String issueKey) {
        issueDetailPage.navigateTo(issueKey);
        assertEquals(issueDetailPage.getDisplayedIssueKey(), issueKey,
                "Issue page should display the requested issue key");
    }

    @And("I click edit")
    public void clickEdit(){
        issueDetailPage.clickEdit();
    }
}
