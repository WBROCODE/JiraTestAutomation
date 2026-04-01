package StepDef.ui;

import Api.BoardApi;
import Api.IssueApi;

import Api.*;
import Driver.ContextInitlizer;
import Driver.DriverFactory;
import Driver.SenarioContext;
import Page.board.BoardConfigPage;
import Page.issue.IssueDetailPage;
import Page.admin.WorkflowBrowserPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.openqa.selenium.WebDriver;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

// step definitions for Workflow Management UI tests
public class WorkflowManagementStep {

    private SenarioContext context = new SenarioContext();
    private ContextInitlizer init = new ContextInitlizer(context);
    private WorkflowBrowserPage workflowBrowserPage = new WorkflowBrowserPage();
    private BoardConfigPage boardConfigPage = new BoardConfigPage();
    private IssueDetailPage issueDetailPage = new IssueDetailPage();

    private IssueApi issueApi = new IssueApi();
    private BoardApi boardApi = new BoardApi();

    // store actual names with timestamps
    private String actualWorkflowName;
    private String actualIssueKey;
    private String boardId;

    // ======= Workflow creation steps =======

    @Given("I navigate to the Workflow admin page")
    public void navigateToWorkflowAdmin() {
        workflowBrowserPage.navigateTo();
        workflowBrowserPage.handleWebSudo("test");
    }

    @When("I create a new workflow with name {string} and description {string}")
    public void createWorkflow(String name, String description) {
        actualWorkflowName = name + System.currentTimeMillis() % 100000;
        workflowBrowserPage.clickAddWorkflow();
        workflowBrowserPage.createWorkflow(actualWorkflowName, description);
    }

    @Then("the workflow {string} should appear on the page")
    public void verifyWorkflowOnPage(String name) {
        // navigate back to workflow list to verify
        workflowBrowserPage.navigateTo();
        workflowBrowserPage.handleWebSudo("test");
        WebDriver driver = DriverFactory.getDriver();
        assertTrue(driver.getPageSource().contains(actualWorkflowName),
                "Workflow " + actualWorkflowName + " should appear on the workflow list page");
    }

    // ======= Board column steps =======

    @Given("a scrum project {string} is set up via API with board and sprint")
    public void setupScrumProject(String projectKey) {
        // add random chars to avoid key collision with previous test runs
        String uniquePrefix = projectKey.substring(0, Math.min(2, projectKey.length()))
                + String.valueOf((char)('A' + (int)(Math.random()*26)))
                + String.valueOf((char)('A' + (int)(Math.random()*26)));
        init.initlizeProject(uniquePrefix, uniquePrefix + "Name");
        String actualKey = context.get(uniquePrefix);
        context.set(projectKey, actualKey);
        System.out.println("Created project with key: " + actualKey);

        // get the board id for this project
        Response boardRes = boardApi.getBoardIdByProject(actualKey,
                context.get("d_user"), context.get("d_pass"));
        boardRes.then().statusCode(200);
        List<?> boards = boardRes.jsonPath().getList("values");
        if (!boards.isEmpty()) {
            boardId = ((java.util.Map<?, ?>) boards.get(0)).get("id").toString();
            context.set(projectKey + "_boardId", boardId);
            System.out.println("Board ID: " + boardId);
        }
    }

    @When("I navigate to the board settings columns page")
    public void navigateToBoardSettings() {
        boardConfigPage.navigateTo(boardId);
    }

    @Then("I should see the default scrum board columns")
    public void verifyDefaultColumns() {
        // Scrum board default columns: To Do, In Progress, Done
        WebDriver driver = DriverFactory.getDriver();
        String src = driver.getPageSource();
        assertTrue(src.contains("To Do") || src.contains("TO DO"),
                "Board should have 'To Do' column");
        assertTrue(src.contains("In Progress") || src.contains("IN PROGRESS"),
                "Board should have 'In Progress' column");
        assertTrue(src.contains("Done") || src.contains("DONE"),
                "Board should have 'Done' column");
    }

    // ======= Issue transition steps =======

    @And("an issue {string} is created in project {string} via API")
    public void createIssue(String summary, String projectKey) {
        String actualKey = context.get(projectKey);
        String timestampedSummary = summary + System.currentTimeMillis() % 100000;

        Response res = issueApi.createIssue(actualKey, timestampedSummary, "Task",
                context.get("d_user"), context.get("d_pass"));
        System.out.println(res.asPrettyString());
        res.then().statusCode(201);

        actualIssueKey = res.jsonPath().getString("key");
        context.set(summary, actualIssueKey);
        System.out.println("Created issue: " + actualIssueKey + " with summary: " + timestampedSummary);
    }

    @When("I navigate to the issue {string} detail page")
    public void navigateToIssue(String summary) {
        String issueKey = context.get(summary);
        if (issueKey == null) issueKey = actualIssueKey;
        issueDetailPage.navigateTo(issueKey);
        // verify the issue page loaded correctly
        String displayedKey = issueDetailPage.getDisplayedIssueKey();
        assertEquals(displayedKey, issueKey, "Issue page should display the correct issue key");
    }

    @And("the issue {string} is transitioned to {string} via API")
    public void transitionIssueViaApi(String summary, String targetStatus) {
        String issueKey = context.get(summary);
        if (issueKey == null) issueKey = actualIssueKey;

        if ("In Progress".equalsIgnoreCase(targetStatus)) {
            init.transitionIssue(issueKey,
                    ContextInitlizer.IssueTransition.START_PROGRESS,
                    context.get("d_user"), context.get("d_pass"));
        } else if ("Resolved".equalsIgnoreCase(targetStatus)) {
            // first check current status
            Response statusRes = issueApi.getIssue(issueKey,
                    context.get("d_user"), context.get("d_pass"));
            String currentStatus = statusRes.jsonPath().getString("fields.status.name");
            if ("Open".equalsIgnoreCase(currentStatus) || "To Do".equalsIgnoreCase(currentStatus)
                    || "Reopened".equalsIgnoreCase(currentStatus)) {
                init.transitionIssue(issueKey,
                        ContextInitlizer.IssueTransition.START_PROGRESS,
                        context.get("d_user"), context.get("d_pass"));
            }
            init.transitionIssue(issueKey,
                    ContextInitlizer.IssueTransition.RESOLVE_ISSUE,
                    context.get("d_user"), context.get("d_pass"));
        } else if ("Closed".equalsIgnoreCase(targetStatus)) {
            init.transitionIssue(issueKey,
                    ContextInitlizer.IssueTransition.CLOSE_ISSUE,
                    context.get("d_user"), context.get("d_pass"));
        }
        System.out.println("Issue " + issueKey + " transitioned to " + targetStatus);
    }

    @Then("the issue {string} status should be {string} via API")
    public void verifyIssueStatusViaApi(String summary, String expectedStatus) {
        String issueKey = context.get(summary);
        if (issueKey == null) issueKey = actualIssueKey;
        Response res = issueApi.getIssue(issueKey,
                context.get("d_user"), context.get("d_pass"));
        res.then().statusCode(200);
        String actualStatus = res.jsonPath().getString("fields.status.name");
        assertEquals(actualStatus, expectedStatus,
                "Issue " + issueKey + " status should be " + expectedStatus + " but was " + actualStatus);
    }
}
