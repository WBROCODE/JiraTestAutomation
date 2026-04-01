package StepDef.api;

import Api.ProjectApi;
import Api.RoleApi;
import Api.WorkFlowSchemaApi;
import Driver.ContextInitlizer;
import Driver.SenarioContext;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;

public class RoleApiStep {

    private SenarioContext context = new SenarioContext();
    private ContextInitlizer init = new ContextInitlizer(context);
    private RoleApi roleApi = new RoleApi();
    private ProjectApi projectApi = new ProjectApi();
    private WorkFlowSchemaApi workflowApi = new WorkFlowSchemaApi();
    private Response response;
    private Response firstResponse;
    private String adminUser = "test";
    private String adminPass = "test";

    // ===================== Role API Steps =====================

    @Given("I create a role with name {string} and description {string}")
    public void createRole(String name, String description) {
        String timestampedName = name.isEmpty() ? name : name + System.currentTimeMillis() % 100000;
        response = roleApi.createRole(timestampedName, description, adminUser, adminPass);
        System.out.println(response.asPrettyString());
    }

    @Given("I create a role with name {string} and description {string} and save as first")
    public void createRoleAndSaveAsFirst(String name, String description) {
        String timestampedName = name + System.currentTimeMillis() % 100000;
        firstResponse = roleApi.createRole(timestampedName, description, adminUser, adminPass);
        System.out.println(firstResponse.asPrettyString());
    }

    @And("the first role creation response status code should be {int}")
    public void firstRoleResponseCode(int statusCode) {
        Assert.assertEquals(firstResponse.getStatusCode(), statusCode);
    }

    @When("I create another role with the same name {string} and description {string}")
    public void createDuplicateRole(String name, String description) {
        String existingName = firstResponse.jsonPath().getString("name");
        response = roleApi.createRole(existingName, description, adminUser, adminPass);
        System.out.println(response.asPrettyString());
    }

    @Given("I create a role with a name longer than 255 characters")
    public void createRoleWithLongName() {
        StringBuilder longName = new StringBuilder();
        for (int i = 0; i < 260; i++) {
            longName.append("A");
        }
        response = roleApi.createRole(longName.toString(), "Long name test", adminUser, adminPass);
        System.out.println(response.asPrettyString());
    }

    @And("the response body should contain the role name")
    public void verifyRoleNameInResponse() {
        String name = response.jsonPath().getString("name");
        Assert.assertNotNull(name);
        Assert.assertFalse(name.isEmpty());
    }

    // ===================== Project API Steps =====================

    @Given("I create a project with key {string} and name {string} with default permission")
    public void createProjectWithDefaultPermission(String key, String name) {
        String timestampedKey = key.isEmpty() ? key : key + System.currentTimeMillis() % 1000;
        String timestampedName = name + System.currentTimeMillis() % 1000;

        Response wfResponse = workflowApi.createWorkflowScheme(
                timestampedName + "schema", adminUser, adminPass);
        String workflowSchemeId = String.valueOf(wfResponse.jsonPath().getInt("id"));

        response = projectApi.createProject(
                timestampedKey, timestampedName, adminUser,
                "Default", workflowSchemeId,
                adminUser, adminPass, true);
        System.out.println(response.asPrettyString());
    }

    @Given("I create a project with key {string} and name {string} with default permission and save as first")
    public void createFirstProject(String key, String name) {
        String timestampedKey = key + System.currentTimeMillis() % 1000;
        String timestampedName = name + System.currentTimeMillis() % 1000;

        Response wfResponse = workflowApi.createWorkflowScheme(
                timestampedName + "schema", adminUser, adminPass);
        String workflowSchemeId = String.valueOf(wfResponse.jsonPath().getInt("id"));

        firstResponse = projectApi.createProject(
                timestampedKey, timestampedName, adminUser,
                "Default", workflowSchemeId,
                adminUser, adminPass, true);
        context.set("dupKey", timestampedKey);
        System.out.println(firstResponse.asPrettyString());
    }

    @And("the first project creation response status code should be {int}")
    public void firstProjectResponseCode(int statusCode) {
        Assert.assertEquals(firstResponse.getStatusCode(), statusCode);
    }

    @When("I create another project with the same key {string} and name {string} with default permission")
    public void createDuplicateProject(String key, String name) {
        String existingKey = context.get("dupKey");
        String timestampedName = name + System.currentTimeMillis() % 1000;

        Response wfResponse = workflowApi.createWorkflowScheme(
                timestampedName + "schema", adminUser, adminPass);
        String workflowSchemeId = String.valueOf(wfResponse.jsonPath().getInt("id"));

        response = projectApi.createProject(
                existingKey, timestampedName, adminUser,
                "Default", workflowSchemeId,
                adminUser, adminPass, true);
        System.out.println(response.asPrettyString());
    }

    // ===================== Project Role Steps =====================

    @Given("a project and a role and a user are initialized")
    public void initProjectRoleUser() {
        init.InitlizeUser("prUser", "password123", "pruser@test.com");
        init.InitlizeRole("prRole", "Test project role");
        init.initlizeProject("PRK", "PRProject");
    }

    @Given("a project and a role are initialized")
    public void initProjectRole() {
        init.InitlizeRole("prRole", "Test project role");
        init.initlizeProject("PRK", "PRProject");
    }

    @Given("a project and a user are initialized")
    public void initProjectUser() {
        init.InitlizeUser("prUser", "password123", "pruser@test.com");
        init.initlizeProject("PRK", "PRProject");
    }

    @Given("a project is initialized")
    public void initProject() {
        init.initlizeProject("PRK", "PRProject");
    }

    @When("I add the user to the project role")
    public void addUserToProjectRole() {
        String projectKey = context.get("PRK");
        int roleId = context.get("prRole_id");
        String username = context.get("prUser");

        List<String> users = new ArrayList<>();
        users.add(username);

        response = projectApi.addUserToRole(
                projectKey, String.valueOf(roleId), users, adminUser, adminPass);
        System.out.println(response.asPrettyString());
    }

    @And("the user is already added to the project role")
    public void userAlreadyInRole() {
        addUserToProjectRole();
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @When("I add the user to the project role again")
    public void addUserToProjectRoleAgain() {
        addUserToProjectRole();
    }

    @When("I add a non-existing user to the project role")
    public void addNonExistingUserToRole() {
        String projectKey = context.get("PRK");
        int roleId = context.get("prRole_id");

        List<String> users = new ArrayList<>();
        users.add("nonExistingUser99999");

        response = projectApi.addUserToRole(
                projectKey, String.valueOf(roleId), users, adminUser, adminPass);
        System.out.println(response.asPrettyString());
    }

    @When("I add the user to a non-existing role in the project")
    public void addUserToNonExistingRole() {
        String projectKey = context.get("PRK");
        String username = context.get("prUser");

        List<String> users = new ArrayList<>();
        users.add(username);

        response = projectApi.addUserToRole(
                projectKey, "99999", users, adminUser, adminPass);
        System.out.println(response.asPrettyString());
    }

    @When("I get users in the project role")
    public void getUsersInProjectRole() {
        String projectKey = context.get("PRK");
        int roleId = context.get("prRole_id");

        response = projectApi.getUsersInRole(
                projectKey, String.valueOf(roleId), adminUser, adminPass);
        System.out.println(response.asPrettyString());
    }

    @When("I get users in a non-existing role in the project")
    public void getUsersInNonExistingRole() {
        String projectKey = context.get("PRK");

        response = projectApi.getUsersInRole(
                projectKey, "99999", adminUser, adminPass);
        System.out.println(response.asPrettyString());
    }

    @And("the response should contain the user")
    public void verifyUserInRoleResponse() {
        String username = context.get("prUser");
        String responseBody = response.asString();
        Assert.assertTrue(responseBody.contains(username),
                "Expected user " + username + " in response but got: " + responseBody);
    }

    @And("the response should have empty actors")
    public void verifyEmptyActors() {
        List<?> actors = response.jsonPath().getList("actors");
        Assert.assertTrue(actors == null || actors.isEmpty(),
                "Expected empty actors but got: " + actors);
    }

    // ===================== Common Verification =====================

    @Then("the response status code should be {int}")
    public void verifyStatusCode(int statusCode) {
        Assert.assertEquals(response.getStatusCode(), statusCode);
    }
}
