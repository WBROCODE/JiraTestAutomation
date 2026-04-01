package StepDef.api;

import Api.IssueApi;
import Driver.SenarioContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.testng.Assert;

import java.util.List;

public class IssueCommentApiStep {

    private final SenarioContext context;
    private final IssueApi issueApi;

    public IssueCommentApiStep(SenarioContext context) {
        this.context = context;
        this.issueApi = new IssueApi();
    }

    @When("I add a comment {string} to issue {string} by API")
    public void i_add_a_comment_to_issue_by_api(String commentBody, String issueSummaryKey) {
        String issueKey = context.get(issueSummaryKey + "_key");
        Assert.assertNotNull(issueKey, "Issue key not found in context for summary key: " + issueSummaryKey);

        Response response = issueApi.addComment(
                issueKey,
                commentBody,
                context.get("c_user"),
                context.get("c_pass")
        );

        context.set("lastRes", response);
        Assert.assertEquals(response.statusCode(), 201, response.asPrettyString());

        context.set("comment_issue_key", issueKey);
        context.set("comment_body_original", commentBody);
        context.set("comment_id", response.jsonPath().getString("id"));
    }

    @When("I edit the comment to {string} by API")
    public void i_edit_the_comment_to_by_api(String updatedCommentBody) {
        Response response = issueApi.updateComment(
                context.get("comment_issue_key"),
                context.get("comment_id"),
                updatedCommentBody,
                context.get("c_user"),
                context.get("c_pass")
        );

        context.set("lastRes", response);
        Assert.assertEquals(response.statusCode(), 200, response.asPrettyString());
        context.set("comment_body_updated", updatedCommentBody);
    }

    @When("I reply to the comment with {string} by API")
    public void i_reply_to_the_comment_with_by_api(String replyCommentBody) {
        Response response = issueApi.addComment(
                context.get("comment_issue_key"),
                replyCommentBody,
                context.get("c_user"),
                context.get("c_pass")
        );

        context.set("lastRes", response);
        Assert.assertEquals(response.statusCode(), 201, response.asPrettyString());
        context.set("comment_reply_body", replyCommentBody);
        context.set("comment_reply_id", response.jsonPath().getString("id"));
    }

    @Then("I should see the updated and reply comments on the issue by API")
    public void i_should_see_the_updated_and_reply_comments_on_the_issue_by_api() {
        Response response = issueApi.getComments(
                context.get("comment_issue_key"),
                context.get("c_user"),
                context.get("c_pass")
        );

        context.set("lastRes", response);
        Assert.assertEquals(response.statusCode(), 200, response.asPrettyString());

        List<String> commentBodies = response.jsonPath().getList("comments.body");
        Assert.assertTrue(commentBodies.contains(context.get("comment_body_updated")),
                "Expected updated comment to be present but got: " + commentBodies);
        Assert.assertTrue(commentBodies.contains(context.get("comment_reply_body")),
                "Expected reply comment to be present but got: " + commentBodies);
    }
}
