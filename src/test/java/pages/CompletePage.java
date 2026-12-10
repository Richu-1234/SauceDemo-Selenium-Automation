package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CompletePage {

    WebDriver driver;

    By pageTitle = By.cssSelector("[data-test='title']");
    By thankYouMessage = By.cssSelector("[data-test='complete-header']");
    By backHomeButton = By.id("back-to-products");

    public CompletePage(WebDriver driver) {
        this.driver = driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle));
    }

    public String getPageTitle() {
        return driver.findElement(pageTitle).getText();
    }

    public String getThankYouMessage() {
        return driver.findElement(thankYouMessage).getText();
    }

    public ProductsPage clickBackHome() {
        driver.findElement(backHomeButton).click();
        return new ProductsPage(driver);
    }
}