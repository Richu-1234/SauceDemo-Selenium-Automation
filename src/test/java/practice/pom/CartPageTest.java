package practice.pom;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;

public class CartPageTest extends BaseTest {

    CartPage cartPage;

    @BeforeMethod
    public void loginAndOpenCart() {
        new LoginPage(driver).login("standard_user", "secret_sauce");
        cartPage = new ProductsPage(driver).goToCart();
    }

    @Test
    public void cartPageTitleIsCorrect() {
        Assert.assertEquals(cartPage.getPageTitle(), "Your Cart");
    }

    @Test
    public void checkoutButtonIsShown() {
        Assert.assertTrue(cartPage.isCheckoutButtonDisplayed());
    }

    @Test
    public void continueShoppingGoesBackToProducts() {
        cartPage.clickContinueShopping();
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
    }
}