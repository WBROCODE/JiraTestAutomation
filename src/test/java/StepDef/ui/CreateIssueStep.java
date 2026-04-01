package StepDef.ui;

import Driver.DriverFactory;
import Page.issue.CreateIssuePage;
import Page.common.NavBar;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class CreateIssueStep {
    private final NavBar navBar = new NavBar(DriverFactory.getDriver());
    private final CreateIssuePage createIssuePage = new CreateIssuePage();

    @And("click Create button")
    public void click_create_button() {
        navBar.clickNavbarElement("create");
    }

    @And("fill in the Summary field with {string}")
    public void fill_in_the_summary_field_with(String summary) {
        createIssuePage.fillSummary(summary);
    }

    @And("choose high from the Priority drowndown menu")
    public void choose_highfrom_the_priority_drowndown_menu() {
        createIssuePage.clickPriorityDropDown();
        createIssuePage.clickHighPriority();
    }

    @And("choose from click Create")
    public void choose_from_click_create() {
        createIssuePage.clickCreate();
    }

    @Then("verify the issue exists.")
    public void verify_the_issue_exists() {
        createIssuePage.assertSuccess();
    }
}
