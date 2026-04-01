package Page.admin;

import Page.base.BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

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

    public void handleIfPresent(String password){
        List<WebElement> list = driver.findElements(By.id("login-form-authenticatePassword"));
        if(!list.isEmpty()){
            wait.until(ExpectedConditions.visibilityOf(passwordInput));
            passwordInput.sendKeys(password);
            confirmBtn.click();
        }
    }
}
