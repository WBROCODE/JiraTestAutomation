package StepDef.api;

import Driver.ContextInitlizer;
import Driver.SenarioContext;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

import java.util.*;

import static org.testng.Assert.assertTrue;

public class UserManagementAPIStep {
    private final SenarioContext cont = new SenarioContext();
    private final ContextInitlizer context = new ContextInitlizer(cont);

    @When("I create a user with username {string}, password {string}, and emailAddress {string}")
    public void createUser(String username, String password, String emailAddress){
        context.InitlizeUser(username, password, emailAddress);
    }

    @Then("I should get a response status 201")
    public void createUserResponse(){
        Response res = cont.get("lastRes");
        res.then().statusCode(201);
    }

    @When("I deactivate a user with username {string}")
    public void deactivateUser(String username){
        context.setUser(cont.get(username), cont.get("d_user"), cont.get("d_pass"));
    }

    @Then("I should get a response status 200")
    public void deactivateUserResponse(){
        Response res = cont.get("lastRes");
        res.then().statusCode(200);
    }

    @And("The user cannot login with username {string} and password {string} anymore")
    public void userCannotLogin(String username, String password){
        context.userLogin(cont.get(username), password);
        Response res = cont.get("lastRes");
        res.then().statusCode(401);
    }

    @And("I can view the user {string} in the result set after I apply the user status filter")
    public void viewUser(String username){
        context.getInactiveUsers(cont.get(username), cont.get("d_user"), cont.get("d_pass"));
        Response res = cont.get("lastRes");
        List<String> usernames = res.jsonPath().getList("name");
        assertTrue(usernames.contains(cont.get(username)));
    }
}
