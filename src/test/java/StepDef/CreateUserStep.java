package StepDef;

import Driver.DriverFactory;
import Page.DefaultDashboardPage;
import Page.LoggedinDashboardPage;
import Page.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import static org.testng.Assert.assertTrue;

//This class was just an environment setup to check things were good before starting the project
public class CreateUserStep {
    private LoginPage loginPage = new LoginPage();
    private DefaultDashboardPage defaultDashboardPage = new DefaultDashboardPage();
    private LoggedinDashboardPage loggedinDashboardPage = new LoggedinDashboardPage();

    @Given("I visit the jira page")
    public void visitLogin(){
        String baseUrl = System.getProperty("baseUrl", "http://localhost:8080");
        DriverFactory.getDriver().get(baseUrl);
    }

    @When("I click on Log In button")
    public void clickLoginButton(){
        defaultDashboardPage.clickLoginBtn();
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
