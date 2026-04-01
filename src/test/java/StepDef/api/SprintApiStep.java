package StepDef.api;

import Api.BoardApi;
import Api.SprintApi;
import Driver.ContextInitlizer;
import Driver.SenarioContext;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.testng.Assert;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class SprintApiStep {

    private final SenarioContext cont;
    private final ContextInitlizer init;
    private final SprintApi sprintApi;
    private final BoardApi boardApi;
    private String formatNowPlusDays(int days) {
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        java.util.Calendar cal = java.util.Calendar.getInstance();
        cal.add(java.util.Calendar.DAY_OF_MONTH, days);
        return sdf.format(cal.getTime());
    }
    public SprintApiStep(SenarioContext cont) {
        this.cont = cont;
        this.init = new ContextInitlizer(cont);
        this.sprintApi = new SprintApi();
        this.boardApi = new BoardApi();
    }

    @Given("default admin credentials are available")
    public void default_admin_credentials_are_available() {
        Assert.assertNotNull(cont.get("d_user"));
        Assert.assertNotNull(cont.get("d_pass"));
    }

    @Given("a project alias {string} named {string} exists")
    public void a_project_alias_named_exists(String projectAlias, String projectName) {
        init.initlizeProject(projectAlias, projectName);
    }

    @Given("an issue summary {string} of type {string} exists in project alias {string}")
    public void an_issue_summary_of_type_exists_in_project_alias(String summary, String issueType, String projectAlias) {
        String projectKey = cont.get(projectAlias);
        init.initializeIssue(projectKey, summary, issueType);

    }

    @Given("a sprint {string} exists for project alias {string}")
    public void a_sprint_exists_for_project_alias(String sprintName, String projectAlias) {
        String projectKey = cont.get(projectAlias);

        Response boardRes = boardApi.getBoardIdByProject(projectKey, cont.get("d_user"), cont.get("d_pass"));
        cont.set("lastRes", boardRes);
        boardRes.then().statusCode(200);

        List<Map<String, Object>> boards = boardRes.jsonPath().getList("values");
        Assert.assertTrue(boards.size() > 0, "No board found for project: " + projectKey);

        String boardId = boards.get(0).get("id").toString();
        cont.set(sprintName + "_boardId", boardId);

        Response createRes = sprintApi.createSprint(
                sprintName,
                boardId,
                cont.get("d_user"),
                cont.get("d_pass")
        );

        cont.set("lastRes", createRes);
        createRes.then().statusCode(201);

        Integer sprintId = createRes.jsonPath().getInt("id");
        cont.set(sprintName, sprintId);
    }

    @Given("sprint {string} is activated for project alias {string}")
    public void sprint_is_activated_for_project_alias(String sprintName, String projectAlias) {
        Integer sprintId = cont.get(sprintName);
        String boardId = cont.get(sprintName + "_boardId");

        if (boardId == null) {
            String projectKey = cont.get(projectAlias);
            Response boardRes = boardApi.getBoardIdByProject(projectKey, cont.get("d_user"), cont.get("d_pass"));
            boardRes.then().statusCode(200);

            List<Map<String, Object>> boards = boardRes.jsonPath().getList("values");
            Assert.assertTrue(boards.size() > 0, "No board found for project: " + projectKey);

            boardId = boards.get(0).get("id").toString();
            cont.set(sprintName + "_boardId", boardId);
        }

        String startDate = formatNowPlusDays(0);
        String endDate = formatNowPlusDays(7);

        cont.set(sprintName + "_startDate", startDate);
        cont.set(sprintName + "_endDate", endDate);

        Response res = sprintApi.activateSprint(
                sprintId,
                sprintName,
                boardId,
                startDate,
                endDate,
                cont.get("d_user"),
                cont.get("d_pass")
        );

        System.out.println("Activate sprint response:");
        System.out.println(res.asPrettyString());

        cont.set("lastRes", res);
    }

    @When("I create a sprint {string} for project alias {string}")
    public void i_create_a_sprint_for_project_alias(String sprintName, String projectAlias) {
        String projectKey = cont.get(projectAlias);

        Response boardRes = boardApi.getBoardIdByProject(projectKey, cont.get("d_user"), cont.get("d_pass"));
        boardRes.then().statusCode(200);

        List<Map<String, Object>> boards = boardRes.jsonPath().getList("values");
        Assert.assertTrue(boards.size() > 0, "No board found for project: " + projectKey);

        String boardId = boards.get(0).get("id").toString();
        cont.set(sprintName + "_boardId", boardId);

        Response res = sprintApi.createSprint(
                sprintName,
                boardId,
                cont.get("d_user"),
                cont.get("d_pass")
        );

        cont.set("lastRes", res);

        if (res.statusCode() == 201) {
            Integer sprintId = res.jsonPath().getInt("id");
            cont.set(sprintName, sprintId);
        }
    }

    @When("I create a sprint {string} with board id {string}")
    public void i_create_a_sprint_with_board_id(String sprintName, String boardId) {
        Response res = sprintApi.createSprint(
                sprintName,
                boardId,
                cont.get("d_user"),
                cont.get("d_pass")
        );

        cont.set("lastRes", res);
    }

    @When("I activate sprint {string} for project alias {string}")
    public void i_activate_sprint_for_project_alias(String sprintName, String projectAlias) {
        Integer sprintId = cont.get(sprintName);
        String boardId = cont.get(sprintName + "_boardId");

        if (boardId == null) {
            String projectKey = cont.get(projectAlias);
            Response boardRes = boardApi.getBoardIdByProject(projectKey, cont.get("d_user"), cont.get("d_pass"));
            boardRes.then().statusCode(200);

            List<Map<String, Object>> boards = boardRes.jsonPath().getList("values");
            Assert.assertTrue(boards.size() > 0, "No board found for project: " + projectKey);

            boardId = boards.get(0).get("id").toString();
            cont.set(sprintName + "_boardId", boardId);
        }

        String startDate = formatNowPlusDays(0);
        String endDate = formatNowPlusDays(7);

        cont.set(sprintName + "_startDate", startDate);
        cont.set(sprintName + "_endDate", endDate);

        Response res = sprintApi.activateSprint(
                sprintId,
                sprintName,
                boardId,
                startDate,
                endDate,
                cont.get("d_user"),
                cont.get("d_pass")
        );

        System.out.println("Activate sprint response status: " + res.statusCode());
        System.out.println("Activate sprint response body:");
        System.out.println(res.asPrettyString());

        cont.set("lastRes", res);
    }

    @When("I add issue {string} to sprint {string}")
    public void i_add_issue_to_sprint(String summary, String sprintName) {
        Integer sprintId = cont.get(sprintName);

        String issueKey = cont.get(summary + "_key");
        if (issueKey == null) {
            throw new RuntimeException("Issue key not found in context for summary: " + summary +
                    ". Please make sure initializeIssue stores summary_key.");
        }

        Response res = sprintApi.addIssueToSprint(
                sprintId,
                Arrays.asList(issueKey),
                cont.get("d_user"),
                cont.get("d_pass")
        );

        cont.set("lastRes", res);
    }

    @When("I add invalid issue key {string} to sprint {string}")
    public void i_add_invalid_issue_key_to_sprint(String issueKey, String sprintName) {
        Integer sprintId = cont.get(sprintName);

        Response res = sprintApi.addIssueToSprint(
                sprintId,
                Arrays.asList(issueKey),
                cont.get("d_user"),
                cont.get("d_pass")
        );

        cont.set("lastRes", res);
    }

    @Given("issue {string} is added to sprint {string}")
    public void issue_is_added_to_sprint(String summary, String sprintName) {
        Integer sprintId = cont.get(sprintName);

        String issueKey = cont.get(summary + "_key");
        if (issueKey == null) {
            throw new RuntimeException("Issue key not found in context for summary: " + summary +
                    ". Please make sure initializeIssue stores summary_key.");
        }

        Response res = sprintApi.addIssueToSprint(
                sprintId,
                Arrays.asList(issueKey),
                cont.get("d_user"),
                cont.get("d_pass")
        );

        cont.set("lastRes", res);
        res.then().statusCode(204);
    }

    @When("I get issues for sprint {string}")
    public void i_get_issues_for_sprint(String sprintName) {
        Integer sprintId = cont.get(sprintName);

        Response res = sprintApi.getSprintIssues(
                sprintId,
                cont.get("d_user"),
                cont.get("d_pass")
        );

        cont.set("lastRes", res);
    }

    @When("I complete sprint {string} for project alias {string}")
    public void i_complete_sprint_for_project_alias(String sprintName, String projectAlias) {
        Integer sprintId = cont.get(sprintName);
        String boardId = cont.get(sprintName + "_boardId");

        if (boardId == null) {
            String projectKey = cont.get(projectAlias);
            Response boardRes = boardApi.getBoardIdByProject(projectKey, cont.get("d_user"), cont.get("d_pass"));
            boardRes.then().statusCode(200);

            List<Map<String, Object>> boards = boardRes.jsonPath().getList("values");
            Assert.assertTrue(boards.size() > 0, "No board found for project: " + projectKey);

            boardId = boards.get(0).get("id").toString();
            cont.set(sprintName + "_boardId", boardId);
        }

        String startDate = cont.get(sprintName + "_startDate");
        String endDate = cont.get(sprintName + "_endDate");

        Assert.assertNotNull(startDate, "startDate is null for sprint: " + sprintName);
        Assert.assertNotNull(endDate, "endDate is null for sprint: " + sprintName);

        Response res = sprintApi.completeSprint(
                sprintId,
                sprintName,
                boardId,
                startDate,
                endDate,
                cont.get("d_user"),
                cont.get("d_pass")
        );

        System.out.println("Complete sprint response status: " + res.statusCode());
        System.out.println("Complete sprint response body:");
        System.out.println(res.asPrettyString());

        cont.set("lastRes", res);
    }

    @Then("the sprint response status code should be {int}")
    public void the_response_status_code_should_be(Integer expectedStatusCode) {
        Response lastRes = cont.get("lastRes");
        Assert.assertNotNull(lastRes, "lastRes is null");
        Assert.assertEquals(lastRes.getStatusCode(), expectedStatusCode.intValue());
    }

    @And("the response sprint name should be {string}")
    public void the_response_sprint_name_should_be(String expectedName) {
        Response lastRes = cont.get("lastRes");
        Assert.assertEquals(lastRes.jsonPath().getString("name"), expectedName);
    }

    @And("the sprint state in response should be {string}")
    public void the_sprint_state_in_response_should_be(String expectedState) {
        Response lastRes = cont.get("lastRes");
        Assert.assertEquals(lastRes.jsonPath().getString("state"), expectedState);
    }

    @And("the sprint issues response should contain issue {string}")
    public void the_sprint_issues_response_should_contain_issue(String summary) {
        Response lastRes = cont.get("lastRes");

        String expectedIssueKey = cont.get(summary + "_key");
        if (expectedIssueKey == null) {
            throw new RuntimeException("Issue key not found in context for summary: " + summary +
                    ". Please make sure initializeIssue stores summary_key.");
        }

        List<String> issueKeys = lastRes.jsonPath().getList("issues.key");
        Assert.assertTrue(issueKeys.contains(expectedIssueKey),
                "Expected issue key not found in sprint issues response: " + expectedIssueKey);
    }
}