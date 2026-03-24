
public class KuxNew {

	package manage_windows;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.chrome.ChromeDriver;

public class Window_methods {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.get("https://www.facebook.com/");

		Window win = driver.manage().window();

		win.maximize();

		Thread.sleep(3000);

		win.minimize();

		Thread.sleep(3000);

		win.fullscreen();

		Thread.sleep(5000);

		Dimension dim = win.getSize();
		System.out.println(dim);

		int h = dim.getHeight();
		int w = dim.getWidth();

		System.out.println("height is : " + h);
		System.out.println("width is :" + w);

		Dimension dim2 = new Dimension(1350, 800);
		win.setSize(dim2);

		Thread.sleep(3000);
		win.setSize(dim);

		Point pt = win.getPosition();
		System.out.println(pt);

		driver.manage().window().maximize();
		pt = win.getPosition();
		System.out.println(pt);
		Thread.sleep(3000);

		Point dim3 = new Point(100, 5);
		win.setPosition(dim3);
		Thread.sleep(3000);
		driver.quit();

	}

}}
