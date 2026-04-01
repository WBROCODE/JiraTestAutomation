package StepDef.api;

import Api.PermissionSchemeApi;
import Api.PermissionSchemeApi.PermissionCapability;
import Driver.SenarioContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

public class PermissionSchemeApiStep {
    private SenarioContext context;
    private PermissionSchemeApi Papi;

    public PermissionSchemeApiStep(SenarioContext context){
        this.context = context;
        Papi = new PermissionSchemeApi();
    }

    @Given("I am authenticated as {string}")
    public void i_am_authenticated_as(String role) {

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

            case "no_login":
                context.set("c_user","WrongUser");
                context.set("c_pass","WrongPass");
                break;

            default:
                throw new RuntimeException("Unknown role: " + role);
        }
    }


    @When("I create a permission scheme with name {string}")
    public void create_permission_scheme(String name) {
        String timestamped_name = name;
        if (!name.equals("")){
            timestamped_name = name + (System.currentTimeMillis() % 100000);
        }
        Response re = Papi.createScheme(timestamped_name, context.get("c_user"), context.get("c_pass"));
        context.set("re",re);
    }

    @When("I add permission {string} to scheme for a role")
    public void i_add_permission_to_scheme_for_role(String capability) {
        PermissionCapability permission = PermissionCapability.from(capability);

        String schemeId = context.get("r_schema_id").toString();
        String roleId = context.get("r_role_id").toString();

        Response re = Papi.addPermissionToScheme(schemeId, permission.toString(), roleId,context.get("c_user"), context.get("c_pass"));
        context.set("re",re);
    }

    @Then("status code should be {int}")
    public void status_code_should_be(int expectedStatus) {
        Response re = context.get("re");
        System.out.println(re.asPrettyString());
        re.then().statusCode(expectedStatus);
    }
}
