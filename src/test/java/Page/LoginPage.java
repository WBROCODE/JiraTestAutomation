package Page;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage{
    @FindBy(name = "os_username")
    private WebElement usernameInput;

    @FindBy(name = "os_password")
    private WebElement passwordInput;

    @FindBy(id = "login")
    private WebElement loginBtn;

    public void login(String username, String password){
        wait.until(ExpectedConditions.visibilityOf(usernameInput));
        usernameInput.sendKeys(username);
        passwordInput.sendKeys(password);
        loginBtn.click();
    }
}
