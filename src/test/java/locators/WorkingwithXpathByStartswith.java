package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class WorkingwithXpathByStartswith {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(5000);
		driver.findElement(By.linkText("Log in")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@value = 'Log in']")).click();
		Thread.sleep(5000);
		//capture error msg
		String printmsg = driver.findElement(By.xpath("//span[starts-with(text(),'Login was')]")).getText();
		System.out.println(printmsg);
		
		String printmsg1 = driver.findElement(By.xpath("//span[ends-with(text(),'again.')]")).getText();
		System.out.println(printmsg1);
		
		driver.quit();
	}

}
