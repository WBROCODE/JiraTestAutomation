package StepDef.ui;

import Page.admin.PermissionSchemePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class PermissionSchemeStep {
    private final PermissionSchemePage permissionSchemePage = new PermissionSchemePage();
    private String name;
    @Given("I am on the permission schemes page")
    public void onPerSchemePage(){
        permissionSchemePage.getPage();
    }

    @When("I create a new permission scheme with name {string}")
    public void newPermissionScheme(String schemeName){
        String timestamped_schemeName = schemeName + (System.currentTimeMillis() % 100000);
        this.name = timestamped_schemeName;
        permissionSchemePage.addNewScheme(timestamped_schemeName);
    }

    @And("I change permission on the scheme {string} to grant permission {string} to role {string}")
    public void changeSchemePermission(String schemeName, String permission, String role){
        permissionSchemePage.changeSchemePermission(this.name, permission, role);
    }

    @Then("I should see the permission {string} is granted to the role {string}")
    public void isPermissionGranted(String permission, String role){
        permissionSchemePage.verifyResult(permission, role);
    }

}
