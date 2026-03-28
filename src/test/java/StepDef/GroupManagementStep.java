package StepDef;

import Api.GroupApi;
import Api.UserApi;
import Driver.SenarioContext;
import Page.GroupBrowserPage;
import Page.EditGroupMembersPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import Driver.DriverFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.testng.Assert.assertTrue;

// step definitions for Group Management UI tests
public class GroupManagementStep {

    private SenarioContext context = new SenarioContext();
    private GroupBrowserPage groupBrowserPage = new GroupBrowserPage();
    private EditGroupMembersPage editGroupMembersPage = new EditGroupMembersPage();
    private GroupApi groupApi = new GroupApi();
    private UserApi userApi = new UserApi();

    // store the actual names after adding timestamp
    private String actualGroupName;
    private String actualUserName;

    @Given("I navigate to the Group Browser page")
    public void navigateToGroupBrowser() {
        groupBrowserPage.navigateTo();
        // handle admin re-auth if needed
        groupBrowserPage.handleWebSudo("test");
    }

    @When("I create a group with name {string}")
    public void createGroupUI(String groupName) {
        // add timestamp so each test run uses a unique name
        actualGroupName = groupName + System.currentTimeMillis() % 100000;
        groupBrowserPage.createGroup(actualGroupName);
    }

    @Then("the group {string} should appear in the groups table")
    public void verifyGroupInTable(String groupName) {
        // navigate to ViewGroup page to avoid pagination issue in Group Browser
        WebDriver driver = DriverFactory.getDriver();
        String baseUrl = System.getProperty("baseUrl", "http://localhost:8080");
        driver.get(baseUrl + "/secure/admin/ViewGroup.jspa?name=" + actualGroupName);
        WebDriverWait wait = new WebDriverWait(driver, 15);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("content")));
        assertTrue(driver.getPageSource().contains(actualGroupName),
                "Group " + actualGroupName + " should exist on ViewGroup page");
    }

    // create a test user via API for later use in UI test
    @Given("a test user {string} is created via API")
    public void createUserViaApi(String userKey) {
        actualUserName = userKey + System.currentTimeMillis() % 100000;
        String email = actualUserName + "@test.com";
        userApi.createUser(actualUserName, "password123", email,
                context.get("d_user"), context.get("d_pass"))
                .then().statusCode(201);
        System.out.println("Created test user: " + actualUserName);
    }

    // create a group via API
    @Given("a group {string} is created via API")
    public void createGroupViaApi(String groupKey) {
        actualGroupName = groupKey + System.currentTimeMillis() % 100000;
        groupApi.createGroup(actualGroupName,
                context.get("d_user"), context.get("d_pass"))
                .then().statusCode(201);
        System.out.println("Created test group: " + actualGroupName);
    }

    @When("I click edit members for group {string}")
    public void clickEditMembers(String groupKey) {
        WebDriver driver = DriverFactory.getDriver();
        String baseUrl = System.getProperty("baseUrl", "http://localhost:8080");
        driver.get(baseUrl + "/secure/admin/UserBrowser.jspa?group=" + actualGroupName);
        groupBrowserPage.clickEditMembers(actualGroupName);
    }

    @When("I add user {string} to the group")
    public void addUserToGroup(String userKey) {
        editGroupMembersPage.addMember(actualUserName);
    }

    @Then("the user {string} should appear in the members list")
    public void verifyUserInMembersList(String userKey) {
        assertTrue(editGroupMembersPage.isMemberInList(actualUserName),
                "User " + actualUserName + " should be in members list");
    }

    // add user to group via API for test setup
    @Given("user {string} is added to group {string} via API")
    public void addUserToGroupViaApi(String userKey, String groupKey) {
        groupApi.addUserToGroup(actualUserName, actualGroupName,
                context.get("d_user"), context.get("d_pass"))
                .then().statusCode(201);
        System.out.println("Added user " + actualUserName + " to group " + actualGroupName);
    }

    @When("I click the member count for group {string}")
    public void clickMemberCount(String groupKey) {
        // navigate directly to UserBrowser filtered by group to avoid pagination
        WebDriver driver = DriverFactory.getDriver();
        String baseUrl = System.getProperty("baseUrl", "http://localhost:8080");
        driver.get(baseUrl + "/secure/admin/UserBrowser.jspa?group=" + actualGroupName);
    }

    @Then("I should see user {string} in the group members page")
    public void verifyUserInGroupMembersPage(String userKey) {
        WebDriver driver = DriverFactory.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, 15);
        // handle WebSudo on user browser page if needed
        groupBrowserPage.handleWebSudo("test");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("content")));
        assertTrue(driver.getPageSource().contains(actualUserName),
                "User " + actualUserName + " should be visible on filtered user list");
    }
}
