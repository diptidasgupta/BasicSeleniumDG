package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class Workingwith_XpathBySurroundings {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(5000);
		
		//click on poor (select poor)- radio button
		driver.findElement(By.xpath("//label[text()='Poor']/../input[@type='radio']")).click();

		Thread.sleep(5000);
		
		driver.quit();
	}

}
