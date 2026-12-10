package practice.testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class GroupsTest {

    WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
    }

    @Test(priority = 1, groups = {"smoke", "regression"})
    public void loginPageTitle() {
        Assert.assertEquals(driver.getTitle(), "Swag Labs");
    }

    @Test(priority = 2, groups = {"smoke", "regression"})
    public void validLogin() {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
    }

    @Test(priority = 3, groups = {"regression"})
    public void emptyLoginShowsError() {
        driver.findElement(By.id("login-button")).click();
        Assert.assertTrue(driver.findElement(By.cssSelector("[data-test='error']")).isDisplayed());
    }

    @Test(priority = 4, groups = {"regression"}, enabled = false)
    public void skippedTest() {
        Assert.fail("This should never run");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
    }
}