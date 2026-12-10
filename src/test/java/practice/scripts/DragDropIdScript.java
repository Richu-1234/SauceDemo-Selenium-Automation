package practice.scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragDropIdScript {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/drag_and_drop");

        System.out.println("Before: box A text = " + driver.findElement(By.id("column-a")).getText());

        new Actions(driver)
                .dragAndDrop(driver.findElement(By.id("column-a")), driver.findElement(By.id("column-b")))
                .perform();
        Thread.sleep(2000);

        System.out.println("After: box A text = " + driver.findElement(By.id("column-a")).getText());

        driver.quit();
    }
}
