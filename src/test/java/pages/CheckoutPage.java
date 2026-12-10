package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    WebDriver driver;

    By pageTitle = By.cssSelector("[data-test='title']");
    By firstNameField = By.id("first-name");
    By lastNameField = By.id("last-name");
    By postalCodeField = By.id("postal-code");
    By continueButton = By.id("continue");
    By cancelButton = By.id("cancel");
    By errorMessage = By.cssSelector("[data-test='error']");   // NEW

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle));
    }

    public String getPageTitle() {
        return driver.findElement(pageTitle).getText();
    }

    public void fillForm(String firstName, String lastName, String postalCode) {
        driver.findElement(firstNameField).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(postalCodeField).sendKeys(postalCode);
    }

    public String getFirstNameValue() {
        return driver.findElement(firstNameField).getAttribute("value");
    }

    public CartPage clickCancel() {
        driver.findElement(cancelButton).click();
        return new CartPage(driver);
    }

    public OverviewPage clickContinue() {
        driver.findElement(continueButton).click();
        return new OverviewPage(driver);
    }

    // NEW: click Continue when we EXPECT an error, so we stay on the form and return nothing
    public void clickContinueExpectingError() {
        driver.findElement(continueButton).click();
    }

    // NEW: wait until the red error box is visible, then read its text
    public String getErrorText() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).getText();
    }
}