package testNgScenarios;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import Pages.LoginPage;
import Pages.CartPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class CartTest {

    WebDriver driver;
    LoginPage login;
    CartPage cart;

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://localhost:8080/medicare2");

        login = new LoginPage(driver);
        login.openLoginForm();
        login.login("abarnachelvarajans@gmail.com", "Chelv@6@j@n");

        cart = new CartPage(driver);
    }

    @Test(priority = 0)
    public void validateOneItemCheckout() {
        cart.viewProducts();
        cart.addProductByIndex(1); // Add first product
        cart.checkout();
        cart.selectAddress();
        cart.fillCardDetails("1234567898765432", "12", "2030", "123");
        cart.payNow();

        String confirmation = cart.getConfirmationMessage();
        System.out.println("Confirmation Message: " + confirmation);
        Assert.assertEquals(confirmation, "Your Order is Confirmed!!",
                "Order confirmation failed for 1 item");
    }

    @Test(priority = 1)
    public void validateTwoItemsCheckout() {
        cart.viewProducts();
        cart.addProductByIndex(1);
        cart.continueShopping();    
        cart.addProductByIndex(2); 
        cart.checkout();
        cart.selectAddress();
        cart.fillCardDetails("1234567898765421", "06", "2028", "456");
        cart.payNow();

        String confirmation = cart.getConfirmationMessage();
        System.out.println("Confirmation Message: " + confirmation);
        Assert.assertEquals(confirmation, "Your Order is Confirmed!!",
                "Order confirmation failed for 2 items");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
