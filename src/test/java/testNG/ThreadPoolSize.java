package testNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class ThreadPoolSize {
	
  @Test(priority = 2, invocationCount=6, threadPoolSize = 3)
  public void abc() {
	  Reporter.log("abc",true);
  }
  
  @Test(priority = 1, invocationCount=3)
  public void abcd() {
	  Reporter.log("abcd",true);
  }
  
  @Test(priority = 3)
  public void abcde() {
	  Reporter.log("abcde",true);
  }
}
