package captcha;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;

import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;

public class HandlingCaptcha {

	public static void main(String[] args) throws IOException, TesseractException {
		// TODO Auto-generated method stub
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--disable-notifications");
		
		WebDriver driver = new ChromeDriver(opt);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		
		driver.get("https://www.irctc.co.in/nget/train-search");
		driver.findElement(By.xpath("//button[contains(@class,'btn btn-primary')]")).click();
		
		driver.findElement(By.partialLinkText("LOGIN")).click();
		
		//take screenshot of captcha
		WebElement img = driver.findElement(By.cssSelector("img[class='captcha-img']"));
		
		File temp = img.getScreenshotAs(OutputType.FILE);
		File dest = new File("./captcha/captchaSS.png");
		FileHandler.copy(temp, dest);
		
		Tesseract tess = new Tesseract();
		tess.setDatapath("D:\\Softwares\\Tess4J-3.4.8-src\\Tess4J\\tessdata");
		
		//call doOCR
		//it will take image as input and return the recognized texts as output
		String image2 =  tess.doOCR(dest);
		String finalText = image2.replace(" ","");
		System.out.println(finalText);
		driver.findElement(By.id("captcha")).sendKeys(finalText);
		
		driver.quit();
		
	}

}
