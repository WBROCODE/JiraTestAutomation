package Page.admin;

import Page.base.BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class ProjectPermissionPage extends BasePage {

    private final By actionsLocator = By.id("project-config-tab-actions");
    private final By useDifferentSchemeLocator = By.id("project-config-permissions-scheme-change");
    private final By schemeSelectLocator = By.xpath("//select[contains(@name,'scheme')]");
    private final By associateButtonLocator = By.id("associate_submit");

    private final AdministratorAccessPage administratorAccessPage = new AdministratorAccessPage();

    public void clickActions() {
        administratorAccessPage.handleIfPresent("test");

        WebElement actionsBtn = wait.until(ExpectedConditions.presenceOfElementLocated(actionsLocator));
        scrollIntoView(actionsBtn);

        try {
            wait.until(ExpectedConditions.elementToBeClickable(actionsBtn)).click();
        } catch (Exception e) {
            jsClick(actionsBtn);
        }
    }

    public void clickUseDifferentScheme() {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(useDifferentSchemeLocator));
        scrollIntoView(element);

        try {
            wait.until(ExpectedConditions.elementToBeClickable(element)).click();
        } catch (Exception e) {
            jsClick(element);
        }

        System.out.println("After click URL: " + driver.getCurrentUrl());

        wait.until(ExpectedConditions.or(
                ExpectedConditions.urlContains("SelectProjectPermissionScheme"),
                ExpectedConditions.visibilityOfElementLocated(schemeSelectLocator)
        ));

        waitForPageLoaded();
    }

    public void selectPermissionScheme(String schemeName) {

        wait.until(ExpectedConditions.urlContains("SelectProjectPermissionScheme"));
        waitForPageLoaded();

        administratorAccessPage.handleIfPresent("test");
        waitForPageLoaded();

        // wait for select
        WebElement dropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(schemeSelectLocator)
        );

        Select select = new Select(dropdown);
        select.selectByVisibleText(schemeName);

        System.out.println("Selected permission scheme: " + schemeName);
    }
    public void clickAssociate() {
        WebElement associateButton = wait.until(ExpectedConditions.elementToBeClickable(associateButtonLocator));
        scrollIntoView(associateButton);

        try {
            associateButton.click();
        } catch (Exception e) {
            jsClick(associateButton);
        }
    }

    public void associatePermissionScheme(String schemeName) {
        clickActions();
        clickUseDifferentScheme();
        selectPermissionScheme(schemeName);
        clickAssociate();
    }

    public boolean isPermissionSchemeDisplayed(String schemeName) {
        String xpath =
                "//*[normalize-space()='" + schemeName + "'] | " +
                        "//th[normalize-space()='Permission Scheme']/following-sibling::td[1][contains(normalize-space(),'" + schemeName + "')] | " +
                        "//dt[normalize-space()='Permission Scheme']/following-sibling::dd[1][contains(normalize-space(),'" + schemeName + "')]";

        waitForPageLoaded();
        return !driver.findElements(By.xpath(xpath)).isEmpty();
    }

    private void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                element
        );
    }

    private void jsClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    private void waitForPageLoaded() {
        wait.until(driver ->
                ((JavascriptExecutor) driver)
                        .executeScript("return document.readyState")
                        .equals("complete")
        );
    }
}