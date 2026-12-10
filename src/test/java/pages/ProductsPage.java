package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class ProductsPage {

    WebDriver driver;

    By productList = By.className("inventory_list");
    By productNames = By.className("inventory_item_name");
    By productDescriptions = By.className("inventory_item_desc");
    By productPrices = By.className("inventory_item_price");
    By productImages = By.cssSelector("img.inventory_item_img");
    By sortDropdown = By.className("product_sort_container");
    By backpackAddButton = By.id("add-to-cart-sauce-labs-backpack");
    By backpackRemoveButton = By.id("remove-sauce-labs-backpack");
    By bikeLightAddButton = By.id("add-to-cart-sauce-labs-bike-light");   // NEW
    By cartIcon = By.cssSelector("[data-test='shopping-cart-link']");
    By cartBadge = By.cssSelector("[data-test='shopping-cart-badge']");   // NEW

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(productList));
    }

    public boolean isProductListDisplayed() {
        return driver.findElement(productList).isDisplayed();
    }

    public int getProductCount() {
        return driver.findElements(productNames).size();
    }

    public int getDescriptionCount() {
        return driver.findElements(productDescriptions).size();
    }

    public int getPriceCount() {
        return driver.findElements(productPrices).size();
    }

    public int getImageCount() {
        return driver.findElements(productImages).size();
    }

    public String getFirstProductName() {
        return driver.findElements(productNames).get(0).getText();
    }

    public void sortBy(String visibleText) {
        new Select(driver.findElement(sortDropdown)).selectByVisibleText(visibleText);
    }

    public List<Double> getPrices() {
        List<Double> prices = new ArrayList<>();
        for (WebElement element : driver.findElements(productPrices)) {
            String text = element.getText().replace("$", "");
            prices.add(Double.parseDouble(text));
        }
        return prices;
    }

    public void addBackpackToCart() {
        driver.findElement(backpackAddButton).click();
    }

    // NEW: click Add to cart on the Bike Light
    public void addBikeLightToCart() {
        driver.findElement(bikeLightAddButton).click();
    }

    public boolean isBackpackRemoveButtonDisplayed() {
        return driver.findElement(backpackRemoveButton).isDisplayed();
    }

    // NEW: read the small number on the cart icon, for example "1"
    public String getCartBadgeText() {
        return driver.findElement(cartBadge).getText();
    }

    public CartPage goToCart() {
        driver.findElement(cartIcon).click();
        return new CartPage(driver);
    }
}