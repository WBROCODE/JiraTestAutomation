package StepDef.ui;

import Driver.SenarioContext;
import Page.common.ProjectPage;
import Page.admin.ProjectPermissionPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.Random;

import static org.testng.Assert.assertTrue;

public class ProjectManagementStep {

    private final SenarioContext context;
    private final ProjectPage projectPage;
    private final ProjectPermissionPage projectPermissionPage;

    public ProjectManagementStep(SenarioContext context) {
        this.context = context;
        this.projectPage = new ProjectPage();
        this.projectPermissionPage = new ProjectPermissionPage();
    }

    @When("I create a Scrum software project from the Projects menu with name {string}")
    public void createScrumSoftwareProjectFromProjectsMenu(String name) {
        String uniqueName = name.replaceAll("[^A-Za-z]", "") + " " + generateAlphabeticString(5);

        context.set("pm_project_name", uniqueName);

        String generatedKey = projectPage.createScrumSoftwareProject(uniqueName);
        context.set("pm_project_key", generatedKey);
    }

    @And("I open the Permissions page for the project")
    public void openThePermissionsPageForTheProject() {
        String projectKey = context.get("pm_project_key");

        System.out.println("Using generated project key: " + projectKey);

        projectPage.navigateToProjectBrowsePage(projectKey);
        projectPage.waitForProjectBrowsePageLoaded(projectKey);

        projectPage.navigateToProjectPermissionPage(projectKey);
        projectPage.waitForProjectPermissionPageLoaded();
    }

    @And("I associate the permission scheme {string}")
    public void associateThePermissionScheme(String schemeName) {
        context.set("pm_expected_scheme", schemeName);
        projectPermissionPage.associatePermissionScheme(schemeName);
    }

    @Then("the project should be created successfully")
    public void theProjectShouldBeCreatedSuccessfully() {
        String projectName = context.get("pm_project_name");
        String projectKey = context.get("pm_project_key");

        assertTrue(projectPage.isProjectCreated(projectName, projectKey));
    }

    @And("the permission scheme should be {string}")
    public void thePermissionSchemeShouldBe(String expectedScheme) {
        assertTrue(projectPermissionPage.isPermissionSchemeDisplayed(expectedScheme));
    }

    private String generateAlphabeticString(int length) {
        String letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        StringBuilder sb = new StringBuilder();
        Random random = new Random();

        for (int i = 0; i < length; i++) {
            sb.append(letters.charAt(random.nextInt(letters.length())));
        }

        return sb.toString();
    }
}