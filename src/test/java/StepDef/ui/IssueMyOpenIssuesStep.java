package StepDef.ui;

import Api.SearchApi;
import Driver.SenarioContext;
import Page.issue.IssueMyOpenIssuesPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.testng.Assert;

import java.util.List;

public class IssueMyOpenIssuesStep {
    private final SenarioContext context;
    private final SearchApi searchApi;
    private final IssueMyOpenIssuesPage issueMyOpenIssuesPage;

    public IssueMyOpenIssuesStep(SenarioContext context) {
        this.context = context;
        this.searchApi = new SearchApi();
        this.issueMyOpenIssuesPage = new IssueMyOpenIssuesPage();
    }

    @When("I login")
    public void i_login() {
        Assert.assertNotNull(context.get("c_user"), "Current user is not set in scenario context.");
        Assert.assertNotNull(context.get("c_pass"), "Current password is not set in scenario context.");
    }

    @Then("I should see {string} and {string} assigned to me")
    public void i_should_see_and_assigned_to_me(String firstIssueSummaryKey, String secondIssueSummaryKey) {
        String jql = "project = " + context.get("MOCK")
                + " AND assignee = currentUser()"
                + " AND resolution = Unresolved";

        Response response = searchApi.search(
                jql,
                context.get("c_user"),
                context.get("c_pass"),
                0
        );

        context.set("lastRes", response);
        Assert.assertEquals(response.statusCode(), 200, response.asPrettyString());

        List<String> issueKeys = response.jsonPath().getList("issues.key");
        Assert.assertTrue(issueKeys.contains(context.get(firstIssueSummaryKey + "_key")),
                "Expected assigned issues to contain " + context.get(firstIssueSummaryKey + "_key") + " but got " + issueKeys);
        Assert.assertTrue(issueKeys.contains(context.get(secondIssueSummaryKey + "_key")),
                "Expected assigned issues to contain " + context.get(secondIssueSummaryKey + "_key") + " but got " + issueKeys);
    }

    @Then("I should see the issue {string}")
    public void iShouldSeeTheIssue(String issueSummary) {
        issueMyOpenIssuesPage.checkIssueExists(issueSummary);
    }


}
