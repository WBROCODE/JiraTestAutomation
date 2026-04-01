package StepDef.ui;

import Page.board.BackLogPage;
import Page.issue.CreateEpicsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.TimeoutException;
import org.testng.Assert;

public class CreateEpicsStep {

    private final BackLogPage backLogPage = new BackLogPage();
    private final CreateEpicsPage epicPanelPage = new CreateEpicsPage();

    @When("I create an epic with epic name {string} and summary {string}")
    public void create_epic(String epicName, String summary) {
        backLogPage.clearBlockingPopups();
        epicPanelPage.createEpic(epicName, summary);
    }

    @Then("I should see epic creation result {string} for epic {string}")
    public void verify_epic_result(String expectedResult, String epicName) {
        switch (expectedResult.toLowerCase()) {
            case "success":
                Assert.assertTrue(epicPanelPage.isEpicDisplayed(epicName), "Epic was not created successfully.");
                break;
            case "fail":
                Assert.assertTrue(epicPanelPage.isValidationDisplayed(), "Validation message was not displayed.");
                break;
            case "unauthorized":
                Assert.assertFalse(epicPanelPage.isEpicDisplayed(epicName), "Developer should not be able to create epic.");
                break;
            default:
                throw new RuntimeException("Unknown expected result: " + expectedResult);
        }
    }
}