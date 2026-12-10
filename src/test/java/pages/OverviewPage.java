package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OverviewPage {

    WebDriver driver;

    By pageTitle = By.cssSelector("[data-test='title']");
    By itemNames = By.className("inventory_item_name");
    By finishButton = By.id("finish");

    public OverviewPage(WebDriver driver) {
        this.driver = driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle));
    }

    public String getPageTitle() {
        return driver.findElement(pageTitle).getText();
    }

    public String getFirstItemName() {
        return driver.findElements(itemNames).get(0).getText();
    }

    public boolean isFinishButtonDisplayed() {
        return driver.findElement(finishButton).isDisplayed();
    }

    // CHANGED: wait until the Finish button is clickable, then click it
    public CompletePage clickFinish() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(finishButton)).click();
        return new CompletePage(driver);
    }
}