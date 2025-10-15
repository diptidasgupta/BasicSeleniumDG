package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Workingwith_xpathbyTextFunction { //or xpath by visible text

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		Thread.sleep(5000);		
		driver.get("https://demowebshop.tricentis.com/");
		
		//click on Search button
		driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
		
		Thread.sleep(5000);
		driver.quit();
	}

}
