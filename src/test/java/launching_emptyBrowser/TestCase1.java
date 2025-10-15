package launching_emptyBrowser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCase1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		
		driver.get("http://www.instagram.com");
		
		//print title
		String str = driver.getTitle();
		System.out.println("the title is "+str);
		
		//get the current url
		String url = driver.getCurrentUrl();
		System.out.println("URL : "+url);
		
		Thread.sleep(2000);
		
		driver.quit();
	}

}
