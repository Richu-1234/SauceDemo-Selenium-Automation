package practice.testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
    }

    @Test
    public void softAssertDemo() {
        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(driver.getTitle(), "Wrong Title 1");
        softAssert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        softAssert.assertEquals(driver.getTitle(), "Wrong Title 2");
        softAssert.assertAll();


    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}