package StepDef.ui;

import Driver.DriverFactory;
import Page.common.DefaultDashboardPage;
import Page.common.LoggedinDashboardPage;
import Page.common.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.testng.Assert.assertTrue;

public class LoginStep {
    private final LoginPage loginPage = new LoginPage();
    private final DefaultDashboardPage defaultDashboardPage = new DefaultDashboardPage();
    private final LoggedinDashboardPage loggedinDashboardPage = new LoggedinDashboardPage();

    @Given("I am logged in as an admin user with username {string} and password {string}")
    public void visitLogin(String username, String password){
        String baseUrl = System.getProperty("baseUrl", "http://localhost:8080");
        DriverFactory.getDriver().get(baseUrl);
        defaultDashboardPage.clickLoginBtn();
        loginPage.login(username, password);
        loggedinDashboardPage.isAvatarDisplayed();
    }

    @Then("I should see my avatar")
    public void testLoggedIn(){
        assertTrue(loggedinDashboardPage.isAvatarDisplayed());
    }
}
