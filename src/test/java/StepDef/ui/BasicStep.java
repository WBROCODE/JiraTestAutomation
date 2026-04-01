package StepDef.ui;

import Api.BaseApi;
import Driver.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;


public class BasicStep {

    private Response response;
    private BaseApi BApi = new BaseApi();

    @Given("I send a GET request to {string} as {string} with {string}")
    public void i_send_get_request_with_basic_auth(String endpoint, String username, String password)  {
        response = BApi.requestSpec
                .auth()
                .preemptive()
                .basic(username, password)
                .when()
                .get(endpoint);
    }

    @Then("the response status should be valid")
    public void the_response_status_should_be() {
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    private WebDriver driver;

    @Given("I open the Jira login page")
    public void i_open_the_jira_login_page() {
        driver = DriverFactory.getDriver();
        String baseUrl = System.getProperty("baseUrl", "http://localhost:8080");
        driver.get(baseUrl);
    }

    @Then("the page title should contain {string}")
    public void the_page_title_should_contain(String expected) {
        Assert.assertTrue(driver.getTitle().contains(expected));
        DriverFactory.teardown();
    }
}