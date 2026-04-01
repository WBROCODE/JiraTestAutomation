package Page.admin;

import Page.base.BasePage;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CreatUserPage extends BasePage{
    @FindBy(id = "user-create-email")
    private WebElement Email;
    @FindBy(id = "user-create-fullname")
    private WebElement Name;
    @FindBy(id = "user-create-username")
    private WebElement Username;
    @FindBy(id = "password")
    private WebElement Password;
    @FindBy(id = "user-create-submit")
    private WebElement Submit;

    public void enterDetail(String username, String email, String password) {
        wait.until(ExpectedConditions.visibilityOf(Email));
        Email.sendKeys(email);
        Name.sendKeys(username);
        Username.sendKeys(username);
        Password.sendKeys(password);
    }

    public void submit(){
        Submit.click();
    }
}
