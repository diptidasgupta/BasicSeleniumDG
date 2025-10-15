package assignments;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.redbus.in/");
		driver.manage().window().maximize();
		
		Dimension newd = new Dimension(600, 700);
		driver.manage().window().setSize(newd);
		
		Dimension size = driver.manage().window().getSize();
		System.out.println("Size: "+size);
		
		driver.quit();
	}

}
