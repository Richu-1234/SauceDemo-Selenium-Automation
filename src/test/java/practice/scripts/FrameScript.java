package practice.scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameScript {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/iframe");

        driver.switchTo().frame("mce_0_ifr");

        WebElement editor = driver.findElement(By.id("tinymce"));
        editor.click();
        editor.sendKeys("Hello from Richu");

        System.out.println("Text (getText): " + editor.getText());
        Thread.sleep(4000);

        driver.switchTo().defaultContent();
        System.out.println("Heading on main page: " + driver.findElement(By.tagName("h3")).getText());

        driver.quit();
    }
}