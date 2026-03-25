package Page;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AdministratorAccessPage extends BasePage{
    @FindBy(id = "login-form-authenticatePassword")
    private WebElement passwordInput;

    @FindBy(id = "login-form-submit")
    private WebElement confirmBtn;

    public void setPasswordInput(String password){
        wait.until(ExpectedConditions.visibilityOf(passwordInput));
        passwordInput.sendKeys(password);
    }

    public void clickConfirmBtn(){
        confirmBtn.click();
    }
}
