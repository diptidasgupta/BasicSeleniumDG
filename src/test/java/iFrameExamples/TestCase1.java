package iFrameExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCase1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://demoqa.com/frames");
		driver.switchTo().frame("frame2");
		
		String str = driver.findElement(By.id("sampleHeading")).getText();
		System.out.println(str);
	}

}
