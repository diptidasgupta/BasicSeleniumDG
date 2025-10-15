package webDriverMethods;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetPosition {
	public static void main(String[] args) {
//launch the browser
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
//navigate to Amazon
		driver.get("https://www.amazon.in/");
//capture the Position
		Point browserposition = driver.manage().window().getPosition();
		System.out.println(browserposition);
		
		driver.quit();
	}
}