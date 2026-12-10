package practice.pom;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;

public class CartItemTest extends BaseTest {

    CartPage cartPage;

    @BeforeMethod
    public void addBackpackAndOpenCart() {
        new LoginPage(driver).login("standard_user", "secret_sauce");
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();
        cartPage = productsPage.goToCart();
    }

    @Test
    public void cartHasOneItem() {
        Assert.assertEquals(cartPage.getCartItemCount(), 1);
    }

    @Test
    public void cartItemIsBackpack() {
        Assert.assertEquals(cartPage.getFirstCartItemName(), "Sauce Labs Backpack");
    }
}
