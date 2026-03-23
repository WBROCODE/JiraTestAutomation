package StepDef;

import Driver.DriverFactory;
import Page.DashboardPage;
import Page.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.testng.Assert.assertEquals;

public class CreateUserStep {
    private LoginPage loginPage = new LoginPage();
    private DashboardPage dashboardPage = new DashboardPage();

    @Given("I visit the jira login page")
    public void visitLogin(){
        String baseUrl = System.getProperty("baseUrl", "http://localhost:8080");
        DriverFactory.getDriver().get(baseUrl);
    }

    @When("I login with username {string} and password {string}")
    public void login(String username, String password){
        loginPage.login(username, password);
    }

    @Then("I should be logged in and see the header {string}")
    public void testLoggedIn(String header){
        assertEquals(dashboardPage.getDashboardText(), header);
    }
}
