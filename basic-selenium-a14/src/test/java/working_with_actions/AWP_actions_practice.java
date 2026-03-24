package working_with_actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AWP_actions_practice {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get("https://automationwithpiyush.vercel.app/actions.html");

		WebElement hover = driver.findElement(By.id("hover-box"));
		Actions act = new Actions(driver);
		act.moveToElement(hover).build().perform();
		Thread.sleep(3000);
		

		WebElement ps = driver.findElement(By.id("click-target"));
		act.click(ps).build().perform();

		Thread.sleep(3000);

		driver.quit();
	}

}
