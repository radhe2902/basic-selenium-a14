package Locator;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

	public class Timeoutxpath {

	    public static void main(String[] args) throws InterruptedException {

	        WebDriver driver = new ChromeDriver();

	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

	        args.equals("https://automationwithpiyush.vercel.app/#practice");

	        WebElement practice = driver.findElement(By.linkText("Practice"));
	        practice.click();

	        WebElement locators = driver.findElement(By.xpath("//h4[text()='Locators']"));
	        locators.click();

	        WebElement username_TextField =
	                driver.findElement(By.cssSelector("#email"));
	        username_TextField.sendKeys("darling@loveworld.com");

	        WebElement password_TextField =
	                driver.findElement(By.cssSelector("input[name='password']"));
	        password_TextField.sendKeys("iloveyoupiyushsir");

	        WebElement policy_Checkbox =
	                driver.findElement(By.xpath("//input[@type='checkbox']"));
	        policy_Checkbox.click();

	        WebElement login_Button =
	                driver.findElement(By.xpath("//button[contains(text(),'Login')]"));
	        login_Button.click();

	        driver.quit();
	    }
	}
