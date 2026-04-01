package Page.issue;

import Page.base.BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CreateEpicsPage extends BasePage {

    private final By epicsToggleLocator = By.xpath("//*[normalize-space()='EPICS' or normalize-space()='Epics']");
    private final By allIssuesLocator = By.xpath("//span[contains(@class,'js-epic-name') and normalize-space()='All issues']");
    private final By createEpicButtonLocator = By.cssSelector("button.js-create-epic");
    private final By epicNameInputLocator = By.id("customfield_10105");
    private final By summaryInputLocator = By.id("summary");
    private final By createButtonLocator = By.id("create-issue-submit");

    private WebElement getDisplayedElement(By locator) {
        for (WebElement element : driver.findElements(locator)) {
            if (element.isDisplayed()) {
                return element;
            }
        }
        throw new RuntimeException("No displayed element found for locator: " + locator);
    }

    public void openEpicsPanel() {
        WebElement epicsToggle = getDisplayedElement(epicsToggleLocator);
        wait.until(ExpectedConditions.elementToBeClickable(epicsToggle)).click();

        WebElement allIssues = getDisplayedElement(allIssuesLocator);

        new Actions(driver)
                .moveToElement(allIssues, 100, -30)
                .perform();

        wait.until(ExpectedConditions.visibilityOfElementLocated(createEpicButtonLocator));

        System.out.println("Hover done, checking + button...");
        System.out.println("Create Epic buttons found: " + driver.findElements(createEpicButtonLocator).size());
    }

    public void clickCreateEpic() {
        WebElement btn = wait.until(ExpectedConditions.visibilityOfElementLocated(createEpicButtonLocator));
        System.out.println("Create Epic button displayed: " + btn.isDisplayed());
        WebElement createEpicButton = wait.until(
                ExpectedConditions.elementToBeClickable(createEpicButtonLocator)
        );
        createEpicButton.click();
    }

    public void fillEpicName(String epicName) {
        WebElement epicNameInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(epicNameInputLocator)
        );
        epicNameInput.clear();
        epicNameInput.sendKeys(epicName);
    }

    public void fillSummary(String summary) {
        WebElement summaryInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(summaryInputLocator)
        );
        summaryInput.clear();
        summaryInput.sendKeys(summary);
    }

    public void clickCreate() {
        wait.until(ExpectedConditions.elementToBeClickable(createButtonLocator)).click();
    }

    public void createEpic(String epicName, String summary) {
        openEpicsPanel();
        clickCreateEpic();
        fillEpicName(epicName);
        fillSummary(summary);
        clickCreate();
    }

    public boolean isEpicDisplayed(String epicName) {
        String xpath = "//*[contains(@class,'ghx-epic')]//*[contains(normalize-space(),'" + epicName + "')]";
        return !driver.findElements(By.xpath(xpath)).isEmpty();
    }

    public boolean isValidationDisplayed() {
        return !driver.findElements(By.cssSelector(".error, .aui-message-error, .field-error")).isEmpty();
    }
}