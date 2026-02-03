package BasicPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SimpleTest {

    public static void main(String[] args) throws InterruptedException {

        // Chrome options for headless execution
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        // Launch browser
        WebDriver driver = new ChromeDriver(options);

        driver.get("https://www.google.com/");
        driver.manage().window().maximize();

        // Locate elements
        WebElement text = driver.findElement(By.name("q"));
        WebElement searchButton = driver.findElement(By.name("btnK"));

        // JavaScript Executor
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Enter text using JS
        js.executeScript("arguments[0].value='selenium';", text);
        Thread.sleep(2000);

        // Click search
        js.executeScript("arguments[0].click();", searchButton);
        Thread.sleep(6000);

        // Scroll down
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        Thread.sleep(2000);

        // Scroll up
        js.executeScript("window.scrollTo(0, 0)");
        Thread.sleep(2000);

        driver.quit();
    }
}
