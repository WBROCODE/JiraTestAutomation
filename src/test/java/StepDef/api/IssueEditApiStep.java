package StepDef.api;

import Api.IssueApi;
import Driver.SenarioContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.testng.Assert;

public class IssueEditApiStep {

    private final SenarioContext context;
    private final IssueApi issueApi;

    public IssueEditApiStep(SenarioContext context) {
        this.context = context;
        this.issueApi = new IssueApi();
    }

    @When("I assign issue {string} to user {string} by API")
    public void i_assign_issue_to_user_by_api(String issueSummaryKey, String assigneeContextKey) {
        String issueKey = context.get(issueSummaryKey + "_key");
        String assigneeName = context.get(assigneeContextKey);

        Assert.assertNotNull(issueKey, "Issue key not found in context for summary key: " + issueSummaryKey);
        Assert.assertNotNull(assigneeName, "Assignee not found in context for key: " + assigneeContextKey);

        Response response = issueApi.assignIssue(
                issueKey,
                assigneeName,
                context.get("c_user"),
                context.get("c_pass")
        );

        context.set("lastRes", response);
        context.set("assigned_issue_key", issueKey);
        context.set("assigned_issue_user", assigneeName);
    }

    @Then("the assign issue response status should be {int}")
    public void the_assign_issue_response_status_should_be(Integer expectedStatusCode) {
        Response response = context.get("lastRes");
        Assert.assertNotNull(response, "No API response stored in scenario context.");
        Assert.assertEquals(response.statusCode(), expectedStatusCode.intValue(), response.asPrettyString());
    }

    @Then("issue {string} should be assigned to user {string} by API")
    public void issue_should_be_assigned_to_user_by_api(String issueSummaryKey, String assigneeContextKey) {
        String issueKey = context.get(issueSummaryKey + "_key");
        String expectedAssignee = context.get(assigneeContextKey);

        Assert.assertNotNull(issueKey, "Issue key not found in context for summary key: " + issueSummaryKey);
        Assert.assertNotNull(expectedAssignee, "Assignee not found in context for key: " + assigneeContextKey);

        Response response = issueApi.getIssue(
                issueKey,
                context.get("c_user"),
                context.get("c_pass")
        );

        context.set("lastRes", response);
        Assert.assertEquals(response.statusCode(), 200, response.asPrettyString());
        Assert.assertEquals(response.jsonPath().getString("fields.assignee.name"), expectedAssignee);
    }
}
