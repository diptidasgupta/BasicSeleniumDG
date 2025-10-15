package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCase1_classname {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(10000);
		driver.findElement(By.id("small-searchterms")).sendKeys("camera");
		
		driver.findElement(By.className("button-1")).click();
		
		Thread.sleep(10000);
		driver.quit();
	}

}
