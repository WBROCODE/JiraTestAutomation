package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BackLogPage extends BasePage{
    private final By CreateButtonLocator = By.cssSelector(".js-add-sprint");
    private final By SprintNameLocator = By.id("ghx-sprint-name");
    private final By SprintCreateButton = By.cssSelector(".ghx-add-sprint-button");
    private final By SprtinStartButton = By.cssSelector(".js-sprint-start");
    private final By IssueToBeDragged = By.cssSelector(".ghx-issue-content");
    private final By SprintDropZone = By.cssSelector(".plan-inline-create-inside");
    public void createSprint(String sprintName) {
        driver.findElement(CreateButtonLocator).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(SprintNameLocator));
        driver.findElement(SprintNameLocator).clear();
        driver.findElement(SprintNameLocator).sendKeys(sprintName);
        driver.findElement(SprintCreateButton).click();
    }

    public void activeSprint() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(SprtinStartButton));
        driver.findElement(SprtinStartButton).click();
    }

    public void dragIssueToSprint() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(SprtinStartButton));
        WebElement issue = driver.findElement(IssueToBeDragged);
        WebElement sprintArea = driver.findElement(SprintDropZone);
        Actions actions = new Actions(driver);

        actions.clickAndHold(issue)
                .pause(Duration.ofMillis(300))
                .moveToElement(sprintArea)
                .pause(Duration.ofMillis(300))
                .release()
                .build()
                .perform();
    }
    public void clearBlockingPopups() {

        WebDriverWait shortWait = new WebDriverWait(driver, 2);

        for (int i = 0; i < 5; i++) {

            boolean handled = false;

            try {
                WebElement gotIt = shortWait.until(
                        ExpectedConditions.elementToBeClickable(
                                By.xpath("//button[normalize-space()='Got it']")
                        )
                );
                gotIt.click();
                handled = true;
                continue;
            } catch (Exception ignored) {}

            try {
                WebElement dialogClose = shortWait.until(
                        ExpectedConditions.elementToBeClickable(
                                By.cssSelector(".aui-close-button")
                        )
                );
                dialogClose.click();
                handled = true;
                continue;
            } catch (Exception ignored) {}

            try {
                WebElement helpTip = shortWait.until(
                        ExpectedConditions.elementToBeClickable(
                                By.cssSelector(".help-tip-close")
                        )
                );
                helpTip.click();
                handled = true;
            } catch (Exception ignored) {}

            if (!handled) break;
        }
    }
}
