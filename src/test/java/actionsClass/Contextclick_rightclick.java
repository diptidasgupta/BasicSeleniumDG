package actionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Contextclick_rightclick {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		//to open chrome browser use class chrome driver
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.com/");
		Thread.sleep(5000);
		Actions act = new Actions(driver);
		
		WebElement elt = driver.findElement(By.id("twotabsearchtextbox"));
		act.contextClick(elt).perform();
	}

}
