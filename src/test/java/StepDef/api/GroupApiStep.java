package StepDef.api;

import Api.GroupApi;
import Driver.ContextInitlizer;
import Driver.SenarioContext;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.testng.Assert;

public class GroupApiStep {

    private SenarioContext context = new SenarioContext();
    private ContextInitlizer init = new ContextInitlizer(context);
    private GroupApi groupApi = new GroupApi();
    private Response response;
    private Response firstResponse;
    private String adminUser = "test";
    private String adminPass = "test";

    // ===================== Group Initialization =====================

    @Given("a group is initialized")
    public void initGroup() {
        init.InitlizedGroup("testGroup");
    }

    @Given("a user is initialized")
    public void initUser() {
        init.InitlizeUser("groupUser", "password123", "groupuser@test.com");
    }

    @Given("a group and a user are initialized")
    public void initGroupAndUser() {
        init.InitlizedGroup("testGroup");
        init.InitlizeUser("groupUser", "password123", "groupuser@test.com");
    }

    // ===================== Create Group =====================

    @Given("I create a group named {string} by API")
    public void createGroup(String groupName) {
        String timestampedName = groupName.isEmpty() ? groupName : groupName + System.currentTimeMillis() % 100000;
        response = groupApi.createGroup(timestampedName, adminUser, adminPass);
        System.out.println(response.asPrettyString());

        if (!groupName.isEmpty() && response.getStatusCode() == 201) {
            context.set(groupName, timestampedName);
        }
    }

    @Given("I create a group with name {string} by group API and save as first")
    public void createGroupAndSaveAsFirst(String groupName) {
        String timestampedName = groupName + System.currentTimeMillis() % 100000;
        firstResponse = groupApi.createGroup(timestampedName, adminUser, adminPass);
        System.out.println(firstResponse.asPrettyString());
    }

    @And("the first group creation response status code should be {int}")
    public void firstGroupResponseCode(int statusCode) {
        Assert.assertEquals(firstResponse.getStatusCode(), statusCode);
    }

    @When("I create another group with the same name {string} by group API")
    public void createDuplicateGroup(String groupName) {
        String existingName = firstResponse.jsonPath().getString("name");
        response = groupApi.createGroup(existingName, adminUser, adminPass);
        System.out.println(response.asPrettyString());
    }

    // ===================== Add User To Group =====================

    @When("I add the user to the group")
    public void addUserToGroup() {
        String userName = context.get("groupUser");
        String groupName = context.get("testGroup");

        response = groupApi.addUserToGroup(userName, groupName, adminUser, adminPass);
        System.out.println(response.asPrettyString());
    }

    @And("the user is already added to the group")
    public void userAlreadyAddedToGroup() {
        addUserToGroup();
        Assert.assertEquals(response.getStatusCode(), 201);
    }

    @When("I add the user to the group again")
    public void addUserToGroupAgain() {
        addUserToGroup();
    }

    @When("I add the user to a non-existing group")
    public void addUserToNonExistingGroup() {
        String userName = context.get("groupUser");
        response = groupApi.addUserToGroup(userName, "nonExistingGroup99999", adminUser, adminPass);
        System.out.println(response.asPrettyString());
    }

    @When("I add a non-existing user to the group")
    public void addNonExistingUserToGroup() {
        String groupName = context.get("testGroup");
        response = groupApi.addUserToGroup("nonExistingUser99999", groupName, adminUser, adminPass);
        System.out.println(response.asPrettyString());
    }

    // ===================== Get Group Members =====================

    @When("I get members in the group")
    public void getMembersInGroup() {
        String groupName = context.get("testGroup");
        response = groupApi.getGroupMembers(groupName, adminUser, adminPass);
        System.out.println(response.asPrettyString());
    }

    @When("I get members in a non-existing group")
    public void getMembersInNonExistingGroup() {
        response = groupApi.getGroupMembers("nonExistingGroup99999", adminUser, adminPass);
        System.out.println(response.asPrettyString());
    }

    // ===================== Common Verification =====================

    @And("the response should contain the group user")
    public void verifyUserInGroupResponse() {
        String userName = context.get("groupUser");
        String responseBody = response.asString();

        Assert.assertTrue(responseBody.contains(userName),
                "Expected user " + userName + " in response but got: " + responseBody);
    }

    @And("the response should contain the created group name")
    public void verifyGroupNameInResponse() {
        String name = response.jsonPath().getString("name");
        Assert.assertNotNull(name);
        Assert.assertFalse(name.isEmpty());
    }

    @Then("the group api response status code should be {int}")
    public void verifyGroupApiStatusCode(int statusCode) {
        Assert.assertEquals(response.getStatusCode(), statusCode);
    }
}