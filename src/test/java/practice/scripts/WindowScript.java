package practice.scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class WindowScript {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/windows");

        String originalWindow = driver.getWindowHandle();
        driver.findElement(By.linkText("Click Here")).click();

        Set<String> allWindows = driver.getWindowHandles();
        for (String handle : allWindows) {
            if (!handle.equals(originalWindow)) {
                driver.switchTo().window(handle);
            }
        }

        System.out.println("New tab heading: " + driver.findElement(By.tagName("h3")).getText());

        driver.close();
        driver.switchTo().window(originalWindow);
        System.out.println("First tab heading: " + driver.findElement(By.tagName("h3")).getText());

        driver.quit();
    }
}
