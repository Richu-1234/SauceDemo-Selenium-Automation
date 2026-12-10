package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CheckoutPage;
import pages.CompletePage;
import pages.LoginPage;
import pages.ProductsPage;

public class CheckoutAutomationTest extends BaseTest {

    CheckoutPage checkoutPage;

    @BeforeMethod
    public void openCheckoutForm() {
        new LoginPage(driver).login("standard_user", "secret_sauce");
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();
        checkoutPage = productsPage.goToCart().goToCheckout();
    }

    @Test(description = "TC_CHKINFO_003: Verify checkout with all fields blank")
    public void TC_CHKINFO_003_allFieldsBlank() {
        checkoutPage.clickContinueExpectingError();
        Assert.assertEquals(checkoutPage.getErrorText(), "Error: First Name is required");
    }

    @Test(description = "TC_CONFIRM_002: Verify order confirmation message")
    public void TC_CONFIRM_002_orderConfirmationMessage() {
        checkoutPage.fillForm("Richu", "Sijee", "87765");
        CompletePage completePage = checkoutPage.clickContinue().clickFinish();
        Assert.assertEquals(completePage.getThankYouMessage(), "Thank you for your order!");
    }
}