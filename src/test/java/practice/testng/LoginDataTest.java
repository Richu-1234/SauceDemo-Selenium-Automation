package practice.testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginDataTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
    }

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return new Object[][] {
                {"standard_user", "secret_sauce", true},
                {"locked_out_user", "secret_sauce", false},
                {"standard_user", "wrong_password", false}
        };
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password, boolean shouldLogin) {
        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();

        boolean loggedIn = driver.getCurrentUrl().contains("inventory.html");
        Assert.assertEquals(loggedIn, shouldLogin, "Login result was not as expected for user: " + username);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}