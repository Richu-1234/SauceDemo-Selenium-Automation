package tests;// Bring in the checking tools from TestNG
import base.BaseTest;
import org.testng.Assert;
// Bring in the label that means "run this before every test"
import org.testng.annotations.BeforeMethod;
// Bring in the label that means "this method is a test"
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;

// "extends base.BaseTest" = child of base.BaseTest, so we get driver, setUp and tearDown for free
public class LoginAutomationTest extends BaseTest {

    // A field: one login page object, shared by all tests in this class
    LoginPage loginPage;

    // Runs before every test, AFTER the parent's setUp (so Chrome is already open)
    @BeforeMethod
    public void initPages() {
        // Create the login page object and give it the browser
        loginPage = new LoginPage(driver);
    }

    // description = your manual test case ID and title
    @Test(description = "TC_LOGIN_001: Verify login with valid credentials")
    public void TC_LOGIN_001_validLogin() {
        // Manual steps 2 to 4: type username, type password, click Login (data from your Excel)
        loginPage.login("standard_user", "secret_sauce");
        // Make a products page object, so we can check the page
        ProductsPage productsPage = new ProductsPage(driver);
        // Expected result part 1: the address now contains inventory.html
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
        // Expected result part 2: the product list is visible
        Assert.assertTrue(productsPage.isProductListDisplayed());
    }

    @Test(description = "TC_LOGIN_002: Verify login with invalid password")
    public void TC_LOGIN_002_invalidPassword() {
        // Your manual test data: standard_user with the wrong password wrong123
        loginPage.login("standard_user", "wrong123");
        // actual = text read from the page, expected = text copied from your Excel
        Assert.assertEquals(loginPage.getErrorText(),
                "Epic sadface: Username and password do not match any user in this service");
    }
    // Manual steps: leave both fields empty, then click Login
    @Test(description = "TC_LOGIN_004: Verify login with empty username and password")
    public void TC_LOGIN_004_emptyUsernameAndPassword() {
        // We type nothing and only click Login
        loginPage.clickLogin();
        // actual = text read from the page, expected = text copied from your Excel
        Assert.assertEquals(loginPage.getErrorText(), "Epic sadface: Username is required");
    }

    // Manual steps: enter locked_out_user and secret_sauce, then click Login
    @Test(description = "TC_LOGIN_007: Verify login with locked-out user")
    public void TC_LOGIN_007_lockedOutUser() {
        // Your manual test data for this case
        loginPage.login("locked_out_user", "secret_sauce");
        // The full stop at the end of the message is part of the expected text
        Assert.assertEquals(loginPage.getErrorText(), "Epic sadface: Sorry, this user has been locked out.");
    }
}
