package initial_days;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookLoginTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.facebook.com/");

        Thread.sleep(3000);

        // Username / Email field
        driver.findElement(By.cssSelector("input[name='email']"))
              .sendKeys("123456789");

        Thread.sleep(3000);

        // Password field
        driver.findElement(By.id("pass"))
              .sendKeys("987456321");

        // Login button
        driver.findElement(By.name("login")).click();

        Thread.sleep(3000);
        driver.quit();
    }
}
