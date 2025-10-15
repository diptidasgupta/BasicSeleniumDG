package assignments;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.redbus.in/");
		driver.manage().window().maximize();
		
		int height = driver.manage().window().getSize().getHeight();
		System.out.println("height: "+height);
		
		int width = driver.manage().window().getSize().getWidth();
		System.out.println("width: "+width);	
		
		driver.quit();
		

	}

}
