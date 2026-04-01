package StepDef.api;

import Api.IssueApi;
import Driver.SenarioContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.testng.Assert;

public class CreateIssueApiStep {

    private final SenarioContext context;
    private final IssueApi issueApi;

    public CreateIssueApiStep(SenarioContext context) {
        this.context = context;
        this.issueApi = new IssueApi();
    }

    @Given("I'm a {string} user")
    public void i_login_as_a_user_with_api(String role) {
        switch (role) {
            case "admin":
                context.set("c_user", context.get("d_user"));
                context.set("c_pass", context.get("d_pass"));
                break;
            case "team lead":
                context.set("c_user", context.get("r_user_lead"));
                context.set("c_pass", context.get("r_user_leadpass"));
                break;
            case "developer":
                context.set("c_user", context.get("r_user_dev"));
                context.set("c_pass", context.get("r_user_devpass"));
                break;
            case "qa":
                context.set("c_user", context.get("r_user_qa"));
                context.set("c_pass", context.get("r_user_qapass"));
                break;
            case "no_login":
                context.set("c_user", "WrongUser");
                context.set("c_pass", "WrongPass");
                break;
            default:
                throw new IllegalArgumentException("Unknown role: " + role);
        }
    }

    @When("I login ,create an issue and specify its priority")
    public void i_can_create_an_issue_and_specify_its_priority() {
        String summary = "api_issue_" + (System.currentTimeMillis() % 100000);
        Response response = issueApi.createIssue(
                context.get("MOCK"),
                summary,
                "Task",
                "High",
                context.get("c_user"),
                context.get("c_pass")
        );

        context.set("lastRes", response);
        context.set("created_issue_summary", summary);

        if (response.statusCode() == 201) {
            context.set("created_issue_id", response.jsonPath().getString("id"));
            context.set("created_issue_key", response.jsonPath().getString("key"));
        }
    }

    @Then("I verify the creation is successful.")
    public void i_verify_the_creation_is_successful() {
        Response createResponse = context.get("lastRes");
        Assert.assertNotNull(createResponse, "No API response stored in scenario context.");
        Assert.assertEquals(createResponse.statusCode(), 201, createResponse.asPrettyString());

        String issueKey = context.get("created_issue_key");
        Assert.assertNotNull(issueKey, "Created issue key was not stored in scenario context.");

        Response issueResponse = issueApi.getIssue(
                issueKey,
                context.get("c_user"),
                context.get("c_pass")
        );

        context.set("lastRes", issueResponse);
        Assert.assertEquals(issueResponse.statusCode(), 200, issueResponse.asPrettyString());
        Assert.assertEquals(issueResponse.jsonPath().getString("fields.summary"), context.get("created_issue_summary"));
        Assert.assertEquals(issueResponse.jsonPath().getString("fields.priority.name"), "High");
    }
}
