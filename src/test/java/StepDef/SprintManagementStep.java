package StepDef;

import Driver.DriverFactory;
import Driver.SenarioContext;
import Page.BackLogPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.testng.Assert;

public class SprintManagementStep {
    private SenarioContext context;
    private BackLogPage backLogPage = new BackLogPage();

    public SprintManagementStep(SenarioContext context){
        this.context = context;
    }

    @And("I navigate to the backlog page")
    public void navigate_to_backlog() {
        String baseUrl = System.getProperty("baseUrl", "http://localhost:8080");
        String finalUrl = baseUrl+"/projects/"+ context.get("MOCK") + "/issues/";
        System.out.println(finalUrl);
        DriverFactory.getDriver().get(finalUrl);
        DriverFactory.getDriver().findElement(By.xpath("//*[@data-label='Backlog']")).click();
        backLogPage.clearBlockingPopups();
    }

    @When("I create a sprint with name {string}")
    public void create_sprint(String sprintName) {
        if (sprintName.equals("Unauthorized")){
            Assert.expectThrows(TimeoutException.class,()->backLogPage.createSprint(sprintName));
            return;
        }
        backLogPage.createSprint(sprintName);
    }

    @And("I attempt to set the sprint to {string}")
    public void set_sprint_state(String state) {
        switch (state.toLowerCase()) {
            case "active":
                backLogPage.dragIssueToSprint();
                backLogPage.activeSprint();

                break;

            case "none":

                break;

            default:
                throw new RuntimeException("Unknown sprint state: " + state);
        }
    }

}
