package StepDef.ui;

import Driver.DriverFactory;
import Page.common.DefaultDashboardPage;
import Page.common.LoggedinDashboardPage;
import Page.common.LoginPage;
import Page.common.NavBar;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class NavBarStep {
    private final DefaultDashboardPage defaultDashboardPage = new DefaultDashboardPage();
    private final LoginPage loginPage = new LoginPage();
    private final LoggedinDashboardPage loggedinDashboardPage = new LoggedinDashboardPage();
    private final NavBar navBar = new NavBar(DriverFactory.getDriver());

    @Given("I'm logged in")
    public void i_m_logged_in() {
        String baseUrl = System.getProperty("baseUrl", "http://localhost:8080");
        DriverFactory.getDriver().get(baseUrl);
        defaultDashboardPage.clickLoginBtn();
        loginPage.login("test", "test");
        Assert.assertTrue(loggedinDashboardPage.isAvatarDisplayed());
    }

    @And("I am on the Jira home page")
    public void i_am_on_the_jira_home_page() {
        Assert.assertFalse(DriverFactory.getDriver().getTitle().isEmpty());
    }

    @When("I click the navbar element {string}")
    public void i_click_the_navbar_element(String elementName) {
        navBar.clickNavbarElement(elementName);
    }

    @Then("the Jira page remains open")
    public void the_jira_page_remains_open() {
        Assert.assertFalse(DriverFactory.getDriver().getTitle().isEmpty());
    }

    @And("I click on the My open issues from the pulldown menu")
    public void clickMyOpenIssues(){
        navBar.clickMyOpenIssues();
    }

    @And("I click on Log out")
    public void clickOnLogOut() {
        navBar.logOut();
    }

}
