package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {
    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;
    private By overlay = By.cssSelector("div.se-pre-con");

    public LoginPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        js = (JavascriptExecutor) driver;
    }

    @FindBy(xpath="//*[@id='login']/a") WebElement loginLink;
    @FindBy(id="username") WebElement emailField;
    @FindBy(id="password") WebElement passwordField;
    @FindBy(xpath="//*[@id=\"loginForm\"]/div[3]/div/input[2]") WebElement loginBtn;
    @FindBy(css = "div.alert.alert-danger") WebElement errorMsg;

    public void openLoginForm() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(overlay));
        wait.until(ExpectedConditions.elementToBeClickable(loginLink));
        js.executeScript("arguments[0].click();", loginLink);
    }

    public void login(String email, String password){
        wait.until(ExpectedConditions.visibilityOf(emailField)).clear();
        emailField.sendKeys(email);
        passwordField.clear();
        passwordField.sendKeys(password);
        wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
    }

    public String getErrorMessage(){
        wait.until(ExpectedConditions.visibilityOf(errorMsg));
        return errorMsg.getText();
    }

    public String getCurrentUrl(){
        return driver.getCurrentUrl();
    }
}
