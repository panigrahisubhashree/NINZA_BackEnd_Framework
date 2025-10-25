package advance_selenium_A3;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class To_Learn_TestNG {


	@Test(invocationCount = 1)
	public void cricbuzz() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.cricbuzz.com/");
	    Reporter.log(" cricbuzz got executed", true);	
	    driver.quit();
		 
	 }
	@Test(invocationCount = 2)
	 public void basketrobin() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://order.baskinrobbins.com/menu/flavors");
		Reporter.log(" basketrobin got executed", true);
		driver.quit();
		 
	}
	
	@Test(invocationCount = 3)
	 public void amazon() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.com/");
		Reporter.log(" amazon got executed", true);	
		driver.quit();
		 
     }
}
