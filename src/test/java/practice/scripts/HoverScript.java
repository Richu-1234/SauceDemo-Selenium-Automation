package practice.scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HoverScript {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/hovers");

        WebElement firstImage = driver.findElement(By.xpath("//img[@alt='User Avatar']"));

        Actions actions = new Actions(driver);
        actions.moveToElement(firstImage).perform();

        Thread.sleep(3000);

        driver.quit();
    }
}