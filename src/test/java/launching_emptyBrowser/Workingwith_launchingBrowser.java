package launching_emptyBrowser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Workingwith_launchingBrowser {

	public static void main(String[] args) throws Exception {
		// Launch empty browser
		
		//to open chrome browser use class chrome driver
		WebDriver driver = new ChromeDriver();
		
		//navigate to demo webshop
		//driver.get("https://demowebshop.tricentis.com/");
		driver.get("https://google.com");
		
		//get the title of the page
		String title = driver.getTitle();
		System.out.println(title);
		
		//printing current url
		String url = driver.getCurrentUrl();
		System.out.println(url);
		
		//getpage source
		//String ps = driver.getPageSource();
		//System.out.println(ps);
		
		Thread.sleep(5000);
		//driver.close();
		driver.quit();

		
	}

}
