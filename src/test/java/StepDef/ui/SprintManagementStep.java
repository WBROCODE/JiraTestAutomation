package StepDef.ui;

import Driver.DriverFactory;
import Driver.SenarioContext;
import Page.board.BackLogPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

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

            case "inactive":
                backLogPage.stopSprint();
                break;

            case "none":

                break;

            default:
                throw new RuntimeException("Unknown sprint state: " + state);
        }
    }
    @When("I can drag {string} to sprint")
    public void i_can_drag_issue_to_sprint(String issueSummary) {
        backLogPage.dragIssueToSprint(issueSummary);
    }

    @When("I navigate to the issue page")
    public void i_navigate_to_issue_page() {
        String baseUrl = System.getProperty("baseUrl", "http://localhost:8080");
        String finalUrl = baseUrl+"/projects/"+ context.get("MOCK") + "/issues/";
        System.out.println(finalUrl);
        DriverFactory.getDriver().get(finalUrl);
    }

    @When("I navigate to the Report Page")
    public void i_navigate_to_report_page() {
        String baseUrl = System.getProperty("baseUrl", "http://localhost:8080");
        String finalUrl = baseUrl+"/projects/"+ context.get("MOCK") + "/issues/";
        System.out.println(finalUrl);
        DriverFactory.getDriver().get(finalUrl);
        DriverFactory.getDriver().findElement(By.xpath("//*[@data-label='Reports']")).click();
        DriverFactory.getDriver().findElement(By.cssSelector(".report-thumbnail-burndown")).click();
        String currentUrl = DriverFactory.getDriver().getCurrentUrl();
        System.out.println("Original URL: " + currentUrl);

        String newUrl = currentUrl.split("&chart=")[0] + "&chart=velocityChart&timeframe=6";

        System.out.println("Modified URL: " + newUrl);

        DriverFactory.getDriver().get(newUrl);
    }

    @When("I download the page")
    public void i_download_the_page() {
        try {
            WebDriver driver = DriverFactory.getDriver();
            WebDriverWait wait = new WebDriverWait(driver, 10);

            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector("canvas")
            ));

            String dirPath = System.getProperty("user.dir") + "/target/report/";
            File dir = new File(dirPath);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dest = new File(dirPath + "velocitychart.png");

            Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);

            System.out.println("Saved screenshot: " + dest.getAbsolutePath());

        } catch (Exception e) {
            throw new RuntimeException();
        }
    }
}
