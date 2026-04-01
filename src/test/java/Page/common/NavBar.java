package Page.common;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.HashMap;
import java.util.Map;

public class NavBar {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By modalBlanket = By.cssSelector("div.aui-blanket");
    private final By dashboardsMenu = By.xpath("//a[contains(normalize-space(),'Dashboards')][1]");
    private final By projectsMenu = By.xpath("//a[@id='browse_link']");
    private final By issuesMenu = By.xpath("//a[contains(normalize-space(),'Issues')][1]");
    private final By boardsMenu = By.xpath("//a[contains(normalize-space(),'Boards')][1]");
    private final By plansMenu = By.xpath("//a[contains(normalize-space(),'Plans')][1]");
    private final By createButton = By.xpath("//a[@id='create_link']");
    private final By searchInput = By.xpath("//input[@id='quickSearchInput']");
    private final By avatarIcon = By.cssSelector("span.aui-avatar-inner img");

    private final Map<String, By> navbarLocators = new HashMap<>();

    public NavBar(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, 15);
        navbarLocators.put("dashboards", dashboardsMenu);
        navbarLocators.put("projects", projectsMenu);
        navbarLocators.put("issues", issuesMenu);
        navbarLocators.put("boards", boardsMenu);
        navbarLocators.put("plans", plansMenu);
        navbarLocators.put("create", createButton);
        navbarLocators.put("search", searchInput);
        navbarLocators.put("avatar", avatarIcon);
    }

    public void search(String text) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
        input.clear();
        input.sendKeys(text);
    }

    public By getNavbarLocator(String label) {
        return navbarLocators.get(label.trim().toLowerCase());
    }

    public void clickNavbarElement(String label) {
        String normalizedLabel = label.trim().toLowerCase();
        By locator = getNavbarLocator(normalizedLabel);
        if (locator == null) {
            throw new IllegalArgumentException("Unsupported navbar element: " + label);
        }
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    public void logOut(){
        clickNavbarElement("avatar");
        WebElement logout = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("log_out")));
        logout.click();
    }

    // "My open issues" are shown after clicking the Issues in the Navbar.
    public void clickMyOpenIssues(){
        //a[@id="filter_lnk_my_lnk"]
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@id=\"filter_lnk_my_lnk\"]"))).click();
    }

}
