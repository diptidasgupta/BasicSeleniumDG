package webDriverMethods;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SetPosition {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		//maximize
		driver.manage().window().maximize();
		//setting position(approach 1)
		driver.manage().window().setPosition(new Point(-4, 400));
		//approach2
		Point position = new Point(500, 500);
		driver.manage().window().setPosition(position);
		driver.quit();
		
	}

}
