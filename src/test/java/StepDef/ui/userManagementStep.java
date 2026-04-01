package StepDef.ui;

import Page.admin.AdministratorAccessPage;
import Page.admin.CreatUserPage;
import Page.admin.UserManagementPage;
import Page.common.DefaultDashboardPage;
import Page.common.LoggedinDashboardPage;
import Page.common.LoginPage;
import Page.common.NavBar;

import Driver.DriverFactory;
import Driver.SenarioContext;
import Page.*;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.util.Map;

public class userManagementStep {
    private SenarioContext context;
    private final DefaultDashboardPage defaultDashboardPage = new DefaultDashboardPage();
    private final LoginPage loginPage = new LoginPage();
    private final LoggedinDashboardPage loggedinDashboardPage = new LoggedinDashboardPage();
    private final AdministratorAccessPage administratorAccessPage = new AdministratorAccessPage();
    private final CreatUserPage createUserPage = new CreatUserPage();
    private final UserManagementPage userManagementPage = new UserManagementPage();
    private final NavBar navBar = new NavBar(DriverFactory.getDriver());

    public userManagementStep(SenarioContext context){
        this.context = context;
    }
    @Given("I am logged in as {string} {string}")
    public void i_am_logged_in_as(String role,String success){
        switch (role) {
            case "admin":
                context.set("c_user",context.get("d_user"));
                context.set("c_pass",context.get("d_pass"));
                break;

            case "regular_user":
                context.set("c_user",context.get("r_user"));
                context.set("c_pass",context.get("r_userpass"));
                break;

            case "lead":
                context.set("c_user",context.get("r_user_lead"));
                context.set("c_pass",context.get("r_user_leadpass"));
                break;

            case "dev":
                context.set("c_user",context.get("r_user_dev"));
                context.set("c_pass",context.get("r_user_devpass"));
                break;

            case "no_login":
                context.set("c_user","WrongUser");
                context.set("c_pass","WrongPass");
                break;

            default:
                throw new RuntimeException("Unknown role: " + role);
        }
        String baseUrl = System.getProperty("baseUrl", "http://localhost:8080");
        DriverFactory.getDriver().get(baseUrl);
        defaultDashboardPage.clickLoginBtn();
        loginPage.login(context.get("c_user"), context.get("c_pass"));
        if (success.equals("success")) {
            Assert.assertTrue(loggedinDashboardPage.isAvatarDisplayed());
        }
    }

    @Given("I navigate to the user create form")
    public void i_navigate_to_user_create_form(){
        String baseUrl = System.getProperty("baseUrl", "http://localhost:8080");
        DriverFactory.getDriver().get(baseUrl+"/secure/admin/user/AddUser!default.jspa");
        administratorAccessPage.setPasswordInput(context.get("c_pass"));
        administratorAccessPage.clickConfirmBtn();
    }

    @Given("I enter user details:")
    public void i_enter_user_details(io.cucumber.datatable.DataTable dataTable){
        Map<String, String> data = dataTable.asMap(String.class, String.class);

        String username = data.get("username");
        String email = data.get("email");
        String password = data.get("password");
        String timestamped_name = username + (System.currentTimeMillis() % 100000);

        createUserPage.enterDetail(timestamped_name, email, password);

        context.set("last_user_name",timestamped_name);
    }

    @When("I submit the form")
    public void i_submit_the_form(){
        createUserPage.submit();
    }

    @Then("I should see {string}")
    public void i_should_see(String expectedResult){
        if (expectedResult.equals("none")){
            return;
        }
        WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), 10L);

        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id(expectedResult))
        );

        Assert.assertTrue(element.isDisplayed());
    }

    @When("I try to create another user with the same username")
    public void i_try_to_create_another_user_with_the_same_username() {
        String username = context.get("last_user_name");
        String baseUrl = System.getProperty("baseUrl", "http://localhost:8080");
        DriverFactory.getDriver().get(baseUrl+"/secure/admin/user/AddUser!default.jspa");

        createUserPage.enterDetail(username, "valid@test.com", "Test@123");

        createUserPage.submit();
    }

    @Given("I am on the user management page")
    public void i_am_on_the_user_management_page() {
        userManagementPage.navigateTo();
        administratorAccessPage.setPasswordInput(context.get("c_pass"));
        administratorAccessPage.clickConfirmBtn();
    }

    @And("I search for {string} with {string} status")
    public void i_search_for_user_with_status(String userKey, String status) {
        userManagementPage.navigateTo();
        String username = context.get(userKey);
        userManagementPage.searchUserByStatus(username, status);
        context.set("searched_username",username);
    }

    @When("I deactivate the first match user")
    public void i_deactivate_the_first_match_user() {
        String username = context.get("searched_username");
        Assert.assertTrue(userManagementPage.matchFirstUserName(username));
        userManagementPage.deactivateFirst();
    }

    @Then("I should see the user in the result list")
    public void i_should_see_the_user_in_the_result_list() {
        String username = context.get("searched_username");
        Assert.assertTrue(userManagementPage.matchFirstUserName(username));
    }

    @Then("I log out")
    public void i_log_out() {
        navBar.logOut();
    }
    @When("I search for {string} with {string} group")
    public void search_user_with_group(String userKey, String groupKey) {
        userManagementPage.navigateTo();
        String username = context.get(userKey);
        String group = context.get(groupKey);
        userManagementPage.searchUserByGroup(username, group);
        context.set("searched_username",username);
    }

    @When("I assign the first user to {string} group")
    public void i_assign_the_first_user_to(String groupKey) {
        String username = context.get("searched_username");
        String groupname = context.get(groupKey);
        Assert.assertTrue(userManagementPage.matchFirstUserName(username));
        userManagementPage.assignFirstTo(groupname);
    }

}
