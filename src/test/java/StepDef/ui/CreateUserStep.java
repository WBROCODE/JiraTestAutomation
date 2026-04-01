package StepDef.ui;

import Driver.DriverFactory;
import Driver.SenarioContext;
import Page.common.DefaultDashboardPage;
import Page.common.LoggedinDashboardPage;
import Page.common.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import static org.testng.Assert.assertTrue;

//This class was just an environment setup to check things were good before starting the project
public class CreateUserStep {
    private final SenarioContext context;
    private final LoginPage loginPage = new LoginPage();
    private final DefaultDashboardPage defaultDashboardPage = new DefaultDashboardPage();
    private final LoggedinDashboardPage loggedinDashboardPage = new LoggedinDashboardPage();

    public CreateUserStep(SenarioContext context) {
        this.context = context;
    }

    @Given("I visit the jira page")
    public void visitLogin(){
        String baseUrl = System.getProperty("baseUrl", "http://localhost:8080");
        DriverFactory.getDriver().get(baseUrl);
    }

    @When("I click on Log In button")
    public void clickLoginButton(){
        defaultDashboardPage.clickLoginBtn();
    }

    @And("I login as a {string} user")
    public void login(String role) {
        switch (role) {
            case "admin":
                loginPage.login(context.get("d_user"), context.get("d_pass"));
                break;
            case "team lead":
                loginPage.login(context.get("r_user_lead"), context.get("r_user_leadpass"));
                break;
            case "developer":
                loginPage.login(context.get("r_user_dev"), context.get("r_user_devpass"));
                break;
            case "qa":
                loginPage.login(context.get("r_user_qa"), context.get("r_user_qapass"));
                break;
            default:
                throw new IllegalArgumentException("Unknown role: " + role);
        }
    }

    @And("I login with username {string} and password {string}")
    public void login(String username, String password){
        loginPage.login(username, password);
    }

    @Then("I should be logged in and see my avatar")
    public void testLoggedIn(){
        assertTrue(loggedinDashboardPage.isAvatarDisplayed());
    }
}
