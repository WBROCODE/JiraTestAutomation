package StepDef.api;

import Api.IssueApi;
import Driver.SenarioContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.testng.Assert;

import java.util.List;

public class IssueBlockUnblockApiStep {

    private final SenarioContext context;
    private final IssueApi issueApi;

    public IssueBlockUnblockApiStep(SenarioContext context) {
        this.context = context;
        this.issueApi = new IssueApi();
    }

    @When("I link issue {string} with relation {string} to issue {string} by API")
    public void i_link_issue_with_relation_to_issue_by_api(String issueSummaryKey,
                                                           String relation,
                                                           String linkedIssueSummaryKey) {
        String issueKey = context.get(issueSummaryKey + "_key");
        String linkedIssueKey = context.get(linkedIssueSummaryKey + "_key");

        Assert.assertNotNull(issueKey, "Issue key not found in context for summary key: " + issueSummaryKey);
        Assert.assertNotNull(linkedIssueKey, "Linked issue key not found in context for summary key: " + linkedIssueSummaryKey);

        Response response = issueApi.linkIssue(
                issueKey,
                relation,
                linkedIssueKey,
                context.get("c_user"),
                context.get("c_pass")
        );

        context.set("lastRes", response);
        Assert.assertEquals(response.statusCode(), 201, response.asPrettyString());
    }

    @Then("issue {string} should show relation {string} to issue {string} by API")
    public void issue_should_show_relation_to_issue_by_api(String issueSummaryKey,
                                                           String relation,
                                                           String linkedIssueSummaryKey) {
        String issueKey = context.get(issueSummaryKey + "_key");
        String linkedIssueKey = context.get(linkedIssueSummaryKey + "_key");

        List<String> linkedIssueKeys = issueApi.getLinkedIssueKeysByRelation(
                issueKey,
                relation,
                context.get("c_user"),
                context.get("c_pass")
        );

        Assert.assertTrue(linkedIssueKeys.contains(linkedIssueKey),
                "Expected relation " + relation + " from " + issueKey + " to include " + linkedIssueKey + " but got " + linkedIssueKeys);
    }
}
