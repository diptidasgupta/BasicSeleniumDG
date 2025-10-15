package webDriverMethods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SetSizeMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.in");
		Dimension sizeOfBrowser = driver.manage().window().getSize();
		
		System.out.println("size of browser"+sizeOfBrowser);		
		//approach 1
		driver.manage().window().setSize(new Dimension(1200,300));
		
		//approach 2
		Dimension newSize = new Dimension (408,768);
		driver.manage().window().setSize(newSize);
		
		driver.quit();		

	}

}
