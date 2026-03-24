package working_with_cssSelector;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelector {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.facebook.com/");
       
        Thread.sleep(3000);
      
              // Click on Create New Account
        WebElement createAccount = driver.findElement(
                By.xpath("//a[text()='Create new account']")
        );
        createAccount.click();

        Thread.sleep(3000);

        // First Name
        WebElement fn = driver.findElement(By.name("firstname"));
        fn.sendKeys("Abhi");
        Thread.sleep(3000);

        // Last Name
        WebElement ln = driver.findElement(By.name("lastname"));
        ln.sendKeys("Jaat");
        Thread.sleep(3000);
      
        // Date of Birth - Day
        WebElement day = driver.findElement(By.id("day"));
        Select selectDay = new Select(day);
        selectDay.selectByVisibleText("7");
        Thread.sleep(2000);

        // Date of Birth - Month
        WebElement month = driver.findElement(By.id("month"));
        Select selectMonth = new Select(month);
        selectMonth.selectByVisibleText("Jan");
        Thread.sleep(2000);

        // Date of Birth - Year
        WebElement year = driver.findElement(By.id("year"));
        Select selectYear = new Select(year);
        selectYear.selectByVisibleText("2026");
        Thread.sleep(2000);

        
        // Mobile Number
        WebElement mb = driver.findElement(By.name("reg_email__"));
        mb.sendKeys("9876541230");
        Thread.sleep(3000);
        
        // Password
        WebElement psd = driver.findElement(By.name("reg_passwd__"));
        psd.sendKeys("qwerty123");

        Thread.sleep(3000);

        // Sign Up Button
        WebElement signup = driver.findElement(By.name("websubmit"));
        signup.click();

        Thread.sleep(5000);
        driver.quit();
    }
}
