package weeklywork;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DekhteHaiKyaHoga {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get(
				"C:\\Users\\Abhishek-Kumar\\eclipse-workspace\\basic-selenium-a14\\src\\test\\java\\weeklywork");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		// Day dropdown
		WebElement dayDD = driver.findElement(By.cssSelector("select[name='birthday_day']"));
		Select daySelect = new Select(dayDD);
		daySelect.selectByIndex(1);
		Thread.sleep(2000);

		// Month dropdown
		WebElement monthDD = driver.findElement(By.xpath("//select[@name='birthday_month']"));
		Select monthSelect = new Select(monthDD);
		monthSelect.selectByValue("3");
		Thread.sleep(2000);

		// Year dropdown
		WebElement yearDD = driver.findElement(By.xpath("//select[contains(@name,'birthday_year')]"));
		Select yearSelect = new Select(yearDD);
		yearSelect.selectByVisibleText("1999");
		Thread.sleep(2000);

		// Hobbies multi-select dropdown
		WebElement hobbiesDD = driver.findElement(By.xpath("//select[contains(@name,'hobbies')]"));
		Select hobbiesSelect = new Select(hobbiesDD);

		List<WebElement> options = hobbiesSelect.getOptions();
		for (WebElement option : options) {
			System.out.println(option.getText());
		}

		hobbiesSelect.selectByVisibleText("Atankvaad Failana");
		hobbiesSelect.selectByVisibleText("Shayari likhna");
		hobbiesSelect.selectByVisibleText("Bomb Banana");
		Thread.sleep(3000);

		if (hobbiesSelect.isMultiple()) {
			hobbiesSelect.deselectAll();
		}

		Thread.sleep(2000);
		driver.quit();
	}
}
