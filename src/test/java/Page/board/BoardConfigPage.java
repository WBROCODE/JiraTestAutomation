package Page.board;

import Page.base.BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.stream.Collectors;

// Page object for Jira Scrum Board configuration page
public class BoardConfigPage extends BasePage {

    // columns tab
    private final By columnsTab = By.cssSelector("a[href*='columns']");

    // column headers on the board settings page
    private final By columnHeaders = By.cssSelector(".ghx-column-header-group .ghx-column h2");

    // navigate to board settings columns page
    public void navigateTo(String boardId) {
        String baseUrl = System.getProperty("baseUrl", "http://localhost:8080");
        driver.get(baseUrl + "/secure/RapidBoard.jspa?rapidView=" + boardId + "&tab=columns");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("ghx-content-main")));
    }

    // get list of column names
    public List<String> getColumnNames() {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(columnHeaders));
        List<WebElement> headers = driver.findElements(columnHeaders);
        return headers.stream()
                .map(e -> e.getText().trim())
                .collect(Collectors.toList());
    }

    // check if a specific column exists
    public boolean hasColumn(String columnName) {
        return getColumnNames().contains(columnName);
    }
}
