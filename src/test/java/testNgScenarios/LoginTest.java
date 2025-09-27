package testNgScenarios;

import org.testng.Assert;
import org.testng.annotations.Test;
import Pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void validateInvalidLogin() {
        LoginPage login = new LoginPage(driver);
        login.openLoginForm();
        login.login("abarnachelvarajans@gmail.com", "wrongPassword");

        String expectedError = "Username and Password is invalid!";
        Assert.assertEquals(login.getErrorMessage(), expectedError,
                "Error message not displayed for invalid login");
    }

    @Test
    public void validateValidLogin() {
        LoginPage login = new LoginPage(driver);
        login.openLoginForm();
        login.login("abarnachelvarajans@gmail.com", "Chelv@6@j@n");

        String expectedUrlContains = "/";
        Assert.assertTrue(login.getCurrentUrl().contains(expectedUrlContains),
                "User not redirected to dashboard after valid login");
    }
}
