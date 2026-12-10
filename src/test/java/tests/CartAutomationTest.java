package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;

import java.util.List;

public class CartAutomationTest extends BaseTest {

    ProductsPage productsPage;

    @BeforeMethod
    public void loginFirst() {
        new LoginPage(driver).login("standard_user", "secret_sauce");
        productsPage = new ProductsPage(driver);
    }

    @Test(description = "TC_CART_001: Verify adding a product to cart")
    public void TC_CART_001_addProductToCart() {
        productsPage.addBackpackToCart();
        Assert.assertTrue(productsPage.isBackpackRemoveButtonDisplayed(), "Remove button was not displayed");
        Assert.assertEquals(productsPage.getCartBadgeText(), "1");
    }

    @Test(description = "TC_CART_004: Verify products displayed in cart (names and count)")
    public void TC_CART_004_productsDisplayedInCart() {
        productsPage.addBackpackToCart();
        productsPage.addBikeLightToCart();
        CartPage cartPage = productsPage.goToCart();
        List<String> names = cartPage.getCartItemNames();
        Assert.assertEquals(names.size(), 2);
        Assert.assertTrue(names.contains("Sauce Labs Backpack"), "Backpack is not in the cart");
        Assert.assertTrue(names.contains("Sauce Labs Bike Light"), "Bike Light is not in the cart");
    }

    @Test(description = "TC_CART_004: Verify quantity of the product in cart")
    public void TC_CART_004_quantityInCart() {
        productsPage.addBackpackToCart();
        CartPage cartPage = productsPage.goToCart();
        Assert.assertEquals(cartPage.getFirstItemQuantity(), "1");
    }

    @Test(description = "TC_CART_004: Verify price of the product in cart")
    public void TC_CART_004_priceInCart() {
        productsPage.addBackpackToCart();
        CartPage cartPage = productsPage.goToCart();
        Assert.assertEquals(cartPage.getFirstItemPrice(), "$29.99");
    }
}
