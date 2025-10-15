package webDriverMethods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetSizeMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.in");
		Dimension sizeOfBrowser = driver.manage().window().getSize();
		
		System.out.println("size of browser"+sizeOfBrowser);
		
		int height = sizeOfBrowser.getHeight();
		System.out.println("height of browser"+height);
		int width = sizeOfBrowser.getWidth();
		System.out.println("width of browser"+width);
		driver.quit();
	}

}
