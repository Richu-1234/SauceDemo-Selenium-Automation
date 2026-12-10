package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class CartPage {

    WebDriver driver;

    By pageTitle = By.cssSelector("[data-test='title']");
    By checkoutButton = By.id("checkout");
    By continueShoppingButton = By.id("continue-shopping");
    By cartItemNames = By.className("inventory_item_name");
    By itemQuantity = By.cssSelector("[data-test='item-quantity']");   // NEW
    By itemPrice = By.className("inventory_item_price");               // NEW

    public CartPage(WebDriver driver) {
        this.driver = driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle));
    }

    public String getPageTitle() {
        return driver.findElement(pageTitle).getText();
    }

    public boolean isCheckoutButtonDisplayed() {
        return driver.findElement(checkoutButton).isDisplayed();
    }

    public void clickContinueShopping() {
        driver.findElement(continueShoppingButton).click();
    }

    public int getCartItemCount() {
        return driver.findElements(cartItemNames).size();
    }

    public String getFirstCartItemName() {
        return driver.findElements(cartItemNames).get(0).getText();
    }

    // NEW: names of all items in the cart, as a list
    public List<String> getCartItemNames() {
        List<String> names = new ArrayList<>();
        for (WebElement element : driver.findElements(cartItemNames)) {
            names.add(element.getText());
        }
        return names;
    }

    // NEW: quantity of the first item, for example "1"
    public String getFirstItemQuantity() {
        return driver.findElements(itemQuantity).get(0).getText();
    }

    // NEW: price of the first item, for example "$29.99"
    public String getFirstItemPrice() {
        return driver.findElements(itemPrice).get(0).getText();
    }

    public CheckoutPage goToCheckout() {
        driver.findElement(checkoutButton).click();
        return new CheckoutPage(driver);
    }
}