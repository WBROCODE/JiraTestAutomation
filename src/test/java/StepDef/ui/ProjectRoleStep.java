package StepDef.ui;

import Page.admin.AdministrationPage;
import Page.admin.AdministratorAccessPage;
import Page.admin.CreatUserPage;
import Page.admin.ProjectRolePage;
import Page.admin.UserManagementPage;
import Page.admin.UsersAndRolesPage;
import Page.common.LoggedinDashboardPage;

import Driver.DriverFactory;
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
    private final UserManagementPage userManagementPage = new UserManagementPage();
    private final CreatUserPage creatUserPage = new CreatUserPage();

    // ----- Create project roles -----
    @Given("I am on the Project Roles page")
    public void navigateProjectRolesPage(){
        loggedinDashboardPage.clickAdminBtn();
        loggedinDashboardPage.clickAdminSystemBtn();
        administratorAccessPage.handleIfPresent("test");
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
        boolean found = false;
        try {
            found = projectRolePage.isRolePresent(roleName);
        }
        catch(Exception e){
            System.out.println("Role does not exist try to create");
        }
        if (!found) {
            projectRolePage.setNameInput(roleName);
            projectRolePage.clickAddRoleButton();
        }
    }

    @And("the user {string} exists")
    public void ensureUserExists(String name){
        userManagementPage.navigateTo();
        if(!userManagementPage.isUserExist(name)){
            String baseUrl = System.getProperty("baseUrl", "http://localhost:8080");
            DriverFactory.getDriver().get(baseUrl+"/secure/admin/user/AddUser!default.jspa");
            creatUserPage.enterDetail(name, name + "@gmail.com", name);
            creatUserPage.submit();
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
        assertTrue(usersAndRolesPage.isUserWithRolePresent(name, role));
    }

    // ----- Filter users based on their roles -----
    @And("the user {string} with role {string} is in the users and roles tables")
    public void ensureUserAndRoleInTable(String name, String role){
        if(!usersAndRolesPage.isUserWithRolePresent(name, role)){
            usersAndRolesPage.clickAddUserToRoleBtn();
            usersAndRolesPage.setName("t", name);
            usersAndRolesPage.setRole(role);
            usersAndRolesPage.clickAddBtn();
        }
    }

    @When("I click on the Roles drop down menu")
    public void clickRolesDropDown(){
        usersAndRolesPage.clickRolesDropBtn();
    }

    @And("select the role {string} I want to filter")
    public void selectRoleFilter(String role){
        usersAndRolesPage.selectFilterRole(role);
    }

    @Then("I should see the user {string} in the users and roles table")
    public void usersAndRolesTableView(String name){
        assertEquals(usersAndRolesPage.getNameFromFilterResult(name), name);
    }
}
