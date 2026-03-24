package Page;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AdministratorAccessPage extends BasePage{
    @FindBy(xpath = "//h1[normalize-space()='Administrator Access']")
    private WebElement header;

    @FindBy(id = "login-form-authenticatePassword")
    private WebElement passwordInput;

    @FindBy(id = "login-form-submit")
    private WebElement confirmBtn;

    public String getHeader(){
        wait.until(ExpectedConditions.visibilityOf(header));
        return header.getText();
    }

    public void setPasswordInput(String password){
        passwordInput.sendKeys(password);
    }

    public void clickConfirmBtn(){
        confirmBtn.click();
    }
}
