package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.List;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    // --- Cart Elements ---
    @FindBy(xpath = "//*[@id='listProducts']/a")
    private WebElement viewProductsLink;

    @FindBy(xpath = "//*[@id='cart']/tfoot/tr[2]/td[4]/a")
    private WebElement checkoutBtn;

    @FindBy(xpath = "/html/body/div[2]/div[1]/div/div/div[1]/div/div/div/a")
    private WebElement addressLink;

    @FindBy(id = "cardNumber")
    private WebElement cardNumber;

    @FindBy(id = "expityMonth")
    private WebElement expMonth;

    @FindBy(id = "expityYear")
    private WebElement expYear;

    @FindBy(id = "cvCode")
    private WebElement CV;

    @FindBy(xpath = "/html/body/div[2]/div[1]/div/div/div[2]/a")
    private WebElement payButton;

    @FindBy(xpath = "//h3[contains(text(),'Your Order is Confirmed!!')]")
    private WebElement confirmationMessage;

    @FindBy(xpath = "//*[@id='cart']/tfoot/tr[2]/td[1]/a") 
    private WebElement continueShoppingLink;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    private void waitForPreloaderToDisappear() {
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("se-pre-con")));
        } catch (TimeoutException e) {
        }
    }

    public void viewProducts() {
        waitForPreloaderToDisappear();
        wait.until(ExpectedConditions.elementToBeClickable(viewProductsLink)).click();
    }

    public void addProductByIndex(int index) {
        waitForPreloaderToDisappear();
        List<WebElement> addButtons = driver.findElements(By.xpath("//*[@id='productListTable']/tbody/tr/td[6]/a[2]/span"));
        if (addButtons.size() >= index) {
            wait.until(ExpectedConditions.elementToBeClickable(addButtons.get(index - 1))).click(); // 1-based index
        } else {
            throw new RuntimeException("Not enough products to add. Requested index: " + index);
        }
    }

    public void continueShopping() {
        waitForPreloaderToDisappear();
        wait.until(ExpectedConditions.elementToBeClickable(continueShoppingLink)).click();
    }

    public void checkout() {
        waitForPreloaderToDisappear();
        wait.until(ExpectedConditions.elementToBeClickable(checkoutBtn)).click();
    }

    public void selectAddress() {
        waitForPreloaderToDisappear();
        wait.until(ExpectedConditions.elementToBeClickable(addressLink)).click();
    }

    public void fillCardDetails(String number, String month, String year, String cvCode) {
        waitForPreloaderToDisappear();
        wait.until(ExpectedConditions.visibilityOf(cardNumber)).sendKeys(number);
        wait.until(ExpectedConditions.visibilityOf(expMonth)).sendKeys(month);
        wait.until(ExpectedConditions.visibilityOf(expYear)).sendKeys(year);
        wait.until(ExpectedConditions.visibilityOf(CV)).sendKeys(cvCode);
    }

    public void payNow() {
        waitForPreloaderToDisappear();
        wait.until(ExpectedConditions.elementToBeClickable(payButton)).click();
    }

    public String getConfirmationMessage() {
        waitForPreloaderToDisappear();
        return wait.until(ExpectedConditions.visibilityOf(confirmationMessage)).getText();
    }
}
