package StepDef;

import Driver.DriverFactory;
import Page.*;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class ProjectRoleStep {
    private LoggedinDashboardPage loggedinDashboardPage = new LoggedinDashboardPage();
    private AdministratorAccessPage administratorAccessPage = new AdministratorAccessPage();
    private AdministrationPage administrationPage = new AdministrationPage();
    private ProjectRolePage projectRolePage = new ProjectRolePage();

    @When("I click on Administration button")
    public void clickOnAdministrationButton(){
        loggedinDashboardPage.clickAdminBtn();
    }

    @And("I click on System from dropdown menu")
    public void clickOnSystem(){
        loggedinDashboardPage.clickAdminSystemBtn();
    }

    @Then("I should see an Administrator Access Page")
    public void administratorAccessPageView(){
        assertEquals(administratorAccessPage.getHeader(), "Administrator Access");
    }

    @When("I input my password {string} to access an administrative function")
    public void inputPasswordForAdminFunc(String password){
        administratorAccessPage.setPasswordInput(password);
    }

    @And("I click on confirm button")
    public void clickOnConfirm(){
        administratorAccessPage.clickConfirmBtn();
    }

    @Then("I should see the Administration page")
    public void adminPageView(){
        assertEquals(administrationPage.getHeader(), "Administration");
    }

    @When("I click on Project roles at the system panel")
    public void clickOnProjectRoles(){
        administrationPage.accessProjectRolesPage();
    }

    @Then("I should see the Project Roles page")
    public void projectRoleView(){
        assertEquals(projectRolePage.getHeader(), "Project Role Browser");
    }

    @When("I input name {string} and description {string} for a project role")
    public void inputFields(String name, String description){
        projectRolePage.setNameInput(name);
        projectRolePage.setDescriptionInput(description);
    }

    @And("I click on Add Project Role button")
    public void clickOnAddProjectRole(){
        projectRolePage.clickAddRoleButton();
    }

    @Then("I should see the created project role name {string} in the project role table")
    public void checkProjectRoleTable(String name){
        assertTrue(projectRolePage.isRolePresent(name));
    }

}
