package locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsSizeof {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("http://www.amazon.in");
		Thread.sleep(20000);
		List<WebElement> list = driver.findElements(By.tagName("img"));
		
		System.out.println("Number of img:" + list.size());
		
		driver.quit();
		
	}

}