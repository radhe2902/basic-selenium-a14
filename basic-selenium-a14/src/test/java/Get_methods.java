import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Get_methods {

    public static void main(String[] args) throws InterruptedException {

        // If ChromeDriver path is not set in system variables
        // System.setProperty("webdriver.chrome.driver", "path/to/chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.instagram.com/");

        String title = driver.getTitle();
        System.out.println("Title: " + title);

        String currentUrl = driver.getCurrentUrl();
        System.out.println("Current URL: " + currentUrl);

        String sourceCode = driver.getPageSource();
        System.out.println("Page Source Length: " + sourceCode.length());

        Thread.sleep(5000);

        // driver.close();  // closes current window
        driver.quit();     // closes all windows
    }
}
