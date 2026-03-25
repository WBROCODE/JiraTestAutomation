package StepDef;

import Page.*;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class ProjectRoleStep {
    private final LoggedinDashboardPage loggedinDashboardPage = new LoggedinDashboardPage();
    private final AdministratorAccessPage administratorAccessPage = new AdministratorAccessPage();
    private final AdministrationPage administrationPage = new AdministrationPage();
    private final ProjectRolePage projectRolePage = new ProjectRolePage();
    private final UsersAndRolesPage usersAndRolesPage = new UsersAndRolesPage();

    // ----- Create project roles -----
    @Given("I am on the Project Roles page using password {string} to get passed the web sudo")
    public void navigateProjectRolesPage(String password){
        loggedinDashboardPage.clickAdminBtn();
        loggedinDashboardPage.clickAdminSystemBtn();
        administratorAccessPage.setPasswordInput(password);
        administratorAccessPage.clickConfirmBtn();
        administrationPage.accessProjectRolesPage();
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

    // ----- Add existing user to a project role -----
    @Given("the project role {string} exists")
    public void ensureProjectRoleExists(String roleName) {
        projectRolePage.getPage();
        if (!projectRolePage.isRolePresent(roleName)) {
            projectRolePage.setNameInput(roleName);
            projectRolePage.clickAddRoleButton();
        }
    }

    @And("I am on the users and roles page of a project settings")
    public void onUsersAndRolesPage(){
        usersAndRolesPage.getPage();
    }

    @When("I click add users to a role button")
    public void addUserToRole(){
        usersAndRolesPage.clickAddUserToRoleBtn();
    }

    @And("I input {string} and choose user {string} from autocomplete for user search")
    public void setUserSearchFromAutoComplete(String input, String name){
        usersAndRolesPage.setName(input, name);
    }

    @And("I choose a role {string}")
    public void chooseRole(String role){
        usersAndRolesPage.setRole(role);
    }

    @And("I click add button")
    public void clickAddBtn(){
        usersAndRolesPage.clickAddBtn();
    }

    @Then("I should see the user {string} with role {string} in the users and roles table")
    public void viewUserAndRoleTable(String name, String role){
        assertEquals(usersAndRolesPage.getNameFromTable(), name);
        assertEquals(usersAndRolesPage.getRoleFromTable(), role);
    }
}
