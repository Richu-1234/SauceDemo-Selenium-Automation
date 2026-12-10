package practice.pom;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.*;

public class CheckoutPageTest extends BaseTest {

    CheckoutPage checkoutPage;

    @BeforeMethod
    public void openCheckoutForm() {
        new LoginPage(driver).login("standard_user", "secret_sauce");
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();
        CartPage cartPage = productsPage.goToCart();
        checkoutPage = cartPage.goToCheckout();
    }

    @Test
    public void checkoutTitleIsCorrect() {
        Assert.assertEquals(checkoutPage.getPageTitle(), "Checkout: Your Information");
    }

    @Test
    public void formAcceptsText() {
        checkoutPage.fillForm("Richu", "Maria", "682030");
        Assert.assertEquals(checkoutPage.getFirstNameValue(), "Richu");
    }
    @Test
    public void cancelGoesBackToCart() {
        CartPage cartPage = checkoutPage.clickCancel();
        Assert.assertEquals(cartPage.getPageTitle(), "Your Cart");
    }
    @Test
    public void continueOpensOverview() {
        checkoutPage.fillForm("Richu", "Maria", "682030");
        OverviewPage overviewPage = checkoutPage.clickContinue();
        Assert.assertEquals(overviewPage.getPageTitle(), "Checkout: Overview");
        Assert.assertEquals(overviewPage.getFirstItemName(), "Sauce Labs Backpack");
        Assert.assertTrue(overviewPage.isFinishButtonDisplayed());
    }
}