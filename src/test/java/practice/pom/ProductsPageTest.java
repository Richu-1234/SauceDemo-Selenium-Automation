package practice.pom;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;

public class ProductsPageTest extends BaseTest {

    ProductsPage productsPage;

    @BeforeMethod
    public void loginAndOpenProducts() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        productsPage = new ProductsPage(driver);
    }

    @Test
    public void productListIsShown() {
        Assert.assertTrue(productsPage.isProductListDisplayed());
    }

    @Test
    public void sixProductsAreShown() {
        Assert.assertEquals(productsPage.getProductCount(), 6);
    }

    @Test
    public void firstProductIsBackpack() {
        Assert.assertEquals(productsPage.getFirstProductName(), "Sauce Labs Backpack");
    }

    @Test
    public void addBackpackShowsRemoveButton() {
        productsPage.addBackpackToCart();
        Assert.assertTrue(productsPage.isBackpackRemoveButtonDisplayed());
    }
}