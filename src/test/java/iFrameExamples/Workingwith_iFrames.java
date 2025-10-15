package iFrameExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Workingwith_iFrames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://www.selenium.dev/selenium/web/iframes.html");
		//working with frame
		driver.switchTo().frame("iframe1");
		driver.findElement(By.id("email")).sendKeys("dipti@gmail.com");
		
		driver.quit();
	}

}
