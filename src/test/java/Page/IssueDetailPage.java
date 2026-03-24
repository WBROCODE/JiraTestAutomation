package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

// Page object for viewing issues in Jira
public class IssueDetailPage extends BasePage {

    private final By issueKey = By.id("key-val");

    // navigate to a specific issue
    public void navigateTo(String issueKeyStr) {
        String baseUrl = System.getProperty("baseUrl", "http://localhost:8080");
        driver.get(baseUrl + "/browse/" + issueKeyStr);
        wait.until(ExpectedConditions.visibilityOfElementLocated(issueKey));
    }

    // verify the page displays the correct issue
    public String getDisplayedIssueKey() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(issueKey)).getText();
    }
}
