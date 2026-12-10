package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProductsAutomationTest extends BaseTest {

    ProductsPage productsPage;

    // Runs after the parent's setUp: log in first, because both cases start on the Products page
    @BeforeMethod
    public void loginFirst() {
        new LoginPage(driver).login("standard_user", "secret_sauce");
        productsPage = new ProductsPage(driver);
    }

    @Test(description = "TC_PROD_001: Verify products are displayed")
    public void TC_PROD_001_productsAreDisplayed() {
        // Expected: 6 products, each with a name, description, price and image
        Assert.assertEquals(productsPage.getProductCount(), 6);
        Assert.assertEquals(productsPage.getDescriptionCount(), 6);
        Assert.assertEquals(productsPage.getPriceCount(), 6);
        Assert.assertEquals(productsPage.getImageCount(), 6);
    }

    @Test(description = "TC_SORT_003: Verify sorting price Low to High")
    public void TC_SORT_003_sortPriceLowToHigh() {
        // Manual steps: open the dropdown, choose Price (low to high)
        productsPage.sortBy("Price (low to high)");

        // actual = prices in the order the page shows them now
        List<Double> actual = productsPage.getPrices();

        // expected = the same prices, sorted from lowest to highest by code
        List<Double> expected = new ArrayList<>(actual);
        Collections.sort(expected);

        // Guard: an empty list would also look "sorted", so check that 6 prices were read
        Assert.assertEquals(actual.size(), 6);
        Assert.assertEquals(actual, expected);
    }
}
