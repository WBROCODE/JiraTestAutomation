package Page.admin;

import Page.base.BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;


// Page object for Jira Workflow administration page
public class WorkflowBrowserPage extends BasePage {

    // WebSudo elements (same as GroupBrowserPage)
    @FindBy(id = "login-form-authenticatePassword")
    private WebElement webSudoPasswordInput;

    private final By webSudoSubmitBtn = By.id("login-form-submit");
    private final By webSudoForm = By.name("webSudoPassword");

    // dialog form inputs are located dynamically since they load via AJAX
    private final By workflowNameBy = By.name("newWorkflowName");
    private final By descriptionBy = By.name("description");

    // navigate to workflow admin page
    public void navigateTo() {
        String baseUrl = System.getProperty("baseUrl", "http://localhost:8080");
        driver.get(baseUrl + "/secure/admin/workflows/ListWorkflows.jspa");
    }

    // handle WebSudo authentication
    public void handleWebSudo(String password) {
        try {
            if (driver.findElements(webSudoForm).size() > 0) {
                wait.until(ExpectedConditions.visibilityOf(webSudoPasswordInput));
                webSudoPasswordInput.clear();
                webSudoPasswordInput.sendKeys(password);
                click(webSudoSubmitBtn);
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("content")));
            }
        } catch (Exception e) {
            // WebSudo not shown, skip
        }
    }

    // click add workflow button which opens a dialog
    public void clickAddWorkflow() {
        By addBtn = By.id("add-workflow");
        click(addBtn);
    }

    // fill in the workflow name and submit inside the dialog
    public void createWorkflow(String name, String description) {
        // wait for dialog form to load
        WebElement nameField = wait.until(ExpectedConditions.visibilityOfElementLocated(workflowNameBy));
        nameField.clear();
        nameField.sendKeys(name);
        if (description != null && !description.isEmpty()) {
            try {
                WebElement descField = driver.findElement(descriptionBy);
                descField.clear();
                descField.sendKeys(description);
            } catch (Exception ignored) {}
        }
        // submit the dialog form
        By submitBtn = By.cssSelector("#add-workflow-dialog .aui-dialog2-footer button.aui-button");
        try {
            click(submitBtn);
        } catch (Exception e) {
            // fallback: try submit by form
            nameField.submit();
        }
    }

    // check if a workflow exists on the page
    public boolean isWorkflowOnPage(String workflowName) {
        return driver.getPageSource().contains(workflowName);
    }
}
