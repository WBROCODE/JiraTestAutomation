package Page.admin;

import Page.base.BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class UserManagementPage extends BasePage{
    @FindBy(xpath = "//h2[normalize-space()='Users']")
    private WebElement header;
    @FindBy(id = "user-filter-userSearchFilter")
    private WebElement Search;
    @FindBy(id = "user-filter-user-filter-active")
    private WebElement Status;
    @FindBy(id = "user-filter-submit")
    private WebElement SearchButton;
    @FindBy(id = "user-filter-group-field")
    private WebElement Group;

    public void navigateTo(){
        String baseUrl = System.getProperty("baseUrl", "http://localhost:8080");
        driver.get(baseUrl+"/secure/admin/user/UserBrowser.jspa");
    }

    public boolean isUserExist(String username) {
        wait.until(ExpectedConditions.visibilityOf(header));
        String xpath = "//table[@id='user_browser_table']//span[normalize-space()='" + username + "']";
        return !driver.findElements(By.xpath(xpath)).isEmpty();
    }

    public void searchUserByStatus(String username, String status) {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOfElementLocated(By.id("user-filter-userSearchFilter"))
        ));
        Search.clear();
        Search.sendKeys(username);
        Select select = new Select(Status);

        if (status.equalsIgnoreCase("active")) {
            select.selectByValue("true");
        } else {
            select.selectByValue("false");
        }

        SearchButton.click();
    }

    public void searchUserByGroup(String username, String group) {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOfElementLocated(By.id("user-filter-userSearchFilter"))
        ));
        Search.clear();
        Search.sendKeys(username);

        Group.clear();
        Group.sendKeys(group);
        Group.sendKeys(Keys.ENTER);
        SearchButton.click();
    }

    public boolean matchFirstUserName(String expectedUsername) {
        List<WebElement> users = new ArrayList<>();
        try {
            users = wait.until(
                    ExpectedConditions.refreshed(
                            ExpectedConditions.numberOfElementsToBeMoreThan(
                                    By.xpath("//span[contains(@class,'username')]"), 0
                            )
                    )
            );
        } catch (TimeoutException e) {
            System.out.println(driver.getCurrentUrl());
        }
        for (WebElement user : users) {
            System.out.println(user.getText().trim());
        }
        WebElement usernameCell = users.get(0);
        String actualUsername = usernameCell.getText().trim();
        return actualUsername.contains(expectedUsername);
    }

    public void deactivateFirst() {
        WebElement deactivateBtn = driver.findElement(By.xpath("//td[@data-cell-type='operations']/a"));
        deactivateBtn.click();
        WebElement checkBox = driver.findElement(By.xpath("//label[@for='user-edit-active']"));
        checkBox.click();
        WebElement sumbitButton = driver.findElement(By.id("user-edit-submit"));
        sumbitButton.click();
    }

    public void assignFirstTo(String groupname) {
        WebElement dotBtn = driver.findElement(By.xpath("//td[@data-cell-type='operations']//span"));
        dotBtn.click();
        WebElement editGroup = driver.findElement(By.xpath("//a[@class='trigger-dialog editgroups_link']"));
        editGroup.click();
        WebElement groupToJoin = driver.findElement(By.id("groupsToJoin-textarea"));
        groupToJoin.sendKeys(groupname);
        groupToJoin.sendKeys(Keys.ENTER);
        WebElement confirmBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-edit-groups-join")));
        confirmBtn.click();
    }
}
