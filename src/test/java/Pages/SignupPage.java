package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class SignupPage {
    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    public SignupPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        js = (JavascriptExecutor) driver;
    }

    private By overlay = By.cssSelector("div.se-pre-con");

    @FindBy(xpath = "//*[@id='signup']/a") WebElement signupLink;

    public void clickSignup() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(overlay));
        wait.until(ExpectedConditions.elementToBeClickable(signupLink));
        js.executeScript("arguments[0].click();", signupLink);
    }

    @FindBy(id="firstName") WebElement firstNameField;
    @FindBy(id="lastName") WebElement lastNameField;
    @FindBy(id="email") WebElement emailField;
    @FindBy(id="contactNumber") WebElement contactNumberField;
    @FindBy(id="password") WebElement passwordField;
    @FindBy(id="confirmPassword") WebElement confirmPasswordField;
    @FindBy(name="Select Role") List<WebElement> SelectRoleRadioButtons;
    @FindBy(xpath="//*[@id='registerForm']/div[8]/div/button") WebElement nextBillingBtn;

    @FindBy(id="addressLineOne") WebElement addressLine1;
    @FindBy(id="addressLineTwo") WebElement addressLine2;
    @FindBy(id="city") WebElement city;
    @FindBy(id="postalCode") WebElement postalCode;
    @FindBy(id="state") WebElement state;
    @FindBy(id="country") WebElement country;
    @FindBy(xpath="//*[@id='billingForm']/div[7]/div/button[2]") WebElement nextConfirmBtn;

    @FindBy(xpath="/html/body/div[2]/div[1]/div/div[2]/div/div/a") WebElement finalConfirmBtn;
    @FindBy(id="successMsg") WebElement successMsg;

    public void enterBasicDetails(String firstName, String lastName, String email, String contact, String password, String role){
        wait.until(ExpectedConditions.visibilityOf(firstNameField)).sendKeys(firstName);
        lastNameField.sendKeys(lastName);
        emailField.sendKeys(email);
        contactNumberField.sendKeys(contact);
        passwordField.sendKeys(password);
        confirmPasswordField.sendKeys(password);

        for(WebElement radio : SelectRoleRadioButtons){
            if(radio.getAttribute("value").equalsIgnoreCase(role)){
                js.executeScript("arguments[0].click();", radio);
                break;
            }
        }

        wait.until(ExpectedConditions.elementToBeClickable(nextBillingBtn)).click();
    }

    public void enterAddressDetails(String line1, String line2, String cityName, String pinCode, String stateName, String countryName){
        wait.until(ExpectedConditions.visibilityOf(addressLine1)).sendKeys(line1);
        addressLine2.sendKeys(line2);
        city.sendKeys(cityName);
        postalCode.sendKeys(pinCode);
        state.sendKeys(stateName);
        country.sendKeys(countryName);
        wait.until(ExpectedConditions.elementToBeClickable(nextConfirmBtn)).click();
    }

    public void confirmSignup(){
        wait.until(ExpectedConditions.invisibilityOfElementLocated(overlay));
        wait.until(ExpectedConditions.elementToBeClickable(finalConfirmBtn));
        js.executeScript("arguments[0].click();", finalConfirmBtn);
    }

    public String getSuccessMessage(){
        By successLocator = By.xpath("//*[contains(text(),'Welcome')]");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successLocator)).getText();
    }
}
