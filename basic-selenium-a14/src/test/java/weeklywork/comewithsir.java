package weeklywork;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class comewithsir {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get("https://www.facebook.com/r.php?entry_point=login");

		// Day dropdown
		WebElement dayDD = driver.findElement(By.id("day"));
		Select daySelect = new Select(dayDD);
		daySelect.selectByVisibleText("2");

		// Month dropdown
		WebElement monthDD = driver.findElement(By.cssSelector("select[aria-label='Month']"));
		Select monthSelect = new Select(monthDD);
		monthSelect.selectByValue("9"); // Sep

		// Year dropdown
		WebElement yearDD = driver.findElement(By.cssSelector("select[aria-label='Year']"));
		Select yearSelect = new Select(yearDD);
		yearSelect.selectByVisibleText("2016");

		// Print all day options
		List<WebElement> days = daySelect.getOptions();
		for (WebElement day : days) {
			System.out.print(day.getText() + " ");
		}

		driver.quit();
	}
}
