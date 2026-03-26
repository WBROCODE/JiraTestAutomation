package StepDef;

import Driver.SenarioContext;
import Page.IssueDetailPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;

import static org.testng.Assert.assertEquals;

public class IssueDetailStep {
    private final IssueDetailPage issueDetailPage = new IssueDetailPage();
    private final SenarioContext context;

    public IssueDetailStep(SenarioContext context) {
        this.context = context;
    }

    @Given("I visit the issue browse page for issue {string}")
    public void visitIssueBrowsePageForIssue(String issueReference) {
        String normalizedReference = issueReference.trim();
        String issueKey = context.get(normalizedReference + "_key");
        if (issueKey == null) {
            issueKey = context.get(normalizedReference);
        }
        if (issueKey == null) {
            issueKey = normalizedReference;
        }

        issueDetailPage.navigateTo(issueKey);
        assertEquals(issueDetailPage.getDisplayedIssueKey(), issueKey,
                "Issue page should display the requested issue key");
    }

    @And("I click edit")
    public void clickEdit(){
        issueDetailPage.clickEdit();
    }
}
