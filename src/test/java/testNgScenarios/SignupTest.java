package testNgScenarios;

import org.testng.Assert;
import org.testng.annotations.Test;
import Pages.SignupPage;

public class SignupTest extends BaseTest {

    @Test
    public void validateSignUpAsUser(){
        SignupPage signup = new SignupPage(driver);

        signup.clickSignup();

        String email = "abarnachelvarajans" + System.currentTimeMillis() + "@gmail.com";

        signup.enterBasicDetails("Abarna", "Chelvarajan", email,
                "8825550422", "Chelv@6@j@n", "User");

        signup.enterAddressDetails("23/56, Tagore Street", "Udaya Nagar", "Bangalore",
                "560016", "Karnataka", "India");

        signup.confirmSignup();

        String expectedMessage = "Welcome!";
        Assert.assertEquals(signup.getSuccessMessage(), expectedMessage,
                "Signup failed - final confirmation mismatch");
    }
}
