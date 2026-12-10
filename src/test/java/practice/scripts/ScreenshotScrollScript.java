package practice.scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class ScreenshotScrollScript {

    public static void main(String[] args) throws IOException, InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        File shot1 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Files.copy(shot1.toPath(), Path.of("login_page.png"), StandardCopyOption.REPLACE_EXISTING);

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
        Thread.sleep(2000);

        File shot2 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Files.copy(shot2.toPath(), Path.of("products_bottom.png"), StandardCopyOption.REPLACE_EXISTING);

        System.out.println("Screenshots saved");
        driver.quit();
    }
}