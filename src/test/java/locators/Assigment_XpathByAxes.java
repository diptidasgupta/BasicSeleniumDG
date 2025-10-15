package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assigment_XpathByAxes {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//navigate to demowebshop
		//pass books in search field
		//click on Search - considering search is non locatable
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//input[@value = 'Search store' and @type = 'text']")).sendKeys("Books");
		
		driver.findElement(By.xpath("//input[@value = 'Search store']/../child::input[@value='Search']")).click();
		Thread.sleep(5000);
	}

}
