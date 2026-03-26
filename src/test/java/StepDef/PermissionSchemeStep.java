package StepDef;

import Page.PermissionSchemePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class PermissionSchemeStep {
    private final PermissionSchemePage permissionSchemePage = new PermissionSchemePage();

    @Given("I am on the permission schemes page")
    public void onPerSchemePage(){
        permissionSchemePage.getPage();
    }

    @When("I create a new permission scheme with name {string}")
    public void newPermissionScheme(String schemeName){
        permissionSchemePage.addNewScheme(schemeName);
    }

    @And("I change permission on the scheme {string} to grant permission {string} to role {string}")
    public void changeSchemePermission(String schemeName, String permission, String role){
        permissionSchemePage.changeSchemePermission(schemeName, permission, role);
    }

    @Then("I should see the permission {string} is granted to the role {string}")
    public void isPermissionGranted(String permission, String role){
        permissionSchemePage.verifyResult(permission, role);
    }

}
