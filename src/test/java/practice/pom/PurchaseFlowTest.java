package practice.pom;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class PurchaseFlowTest extends BaseTest {

    @Test
    public void userCanBuyBackpack() {
        new LoginPage(driver).login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();

        CartPage cartPage = productsPage.goToCart();
        CheckoutPage checkoutPage = cartPage.goToCheckout();

        checkoutPage.fillForm("Richu", "Maria", "682030");
        OverviewPage overviewPage = checkoutPage.clickContinue();
        CompletePage completePage = overviewPage.clickFinish();

        Assert.assertEquals(completePage.getPageTitle(), "Checkout: Complete!");
        Assert.assertEquals(completePage.getThankYouMessage(), "Thank you for your order!");
    }

    @Test
    public void backHomeReturnsToProducts() {
        new LoginPage(driver).login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();

        CheckoutPage checkoutPage = productsPage.goToCart().goToCheckout();
        checkoutPage.fillForm("Richu", "Maria", "682030");
        CompletePage completePage = checkoutPage.clickContinue().clickFinish();

        completePage.clickBackHome();
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
    }
}
