package takesScreenshot;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Workingwith_getScreenshotas {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.myntra.com/");
		
		//take screenshot of web page
		//step 1: typecast driver reference into TakeScreenshot Interface
		TakesScreenshot ts = (TakesScreenshot) driver;
		
		//step 2: using the object reference ,call getScreenshotAs()
		//pass the argument and store that in local variable called TEMP
		
		File temp = ts.getScreenshotAs(OutputType.FILE);
		
		//Step 3: define a permanent destination
		File dest = new File ("./Screenshots/myntra.png");
		
		//Step 4:copy and paste the screenshot from temp to dest
		FileHandler.copy(temp, dest); 
		
	}

}
