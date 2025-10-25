package webdriver_methods;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.chrome.ChromeDriver;

public class ToExploreNavigateMethod {

	public static void main(String[] args) throws MalformedURLException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		/// Different way of open application without using get method
		
		//driver.navigate().to("https://www.linkedin.com/feed/");
		
		//driver.navigate().to(new URL("https://www.linkedin.com/feed/")); 
		/*choose to(URL url) option and inside bracket create object for url in 
		small letter and press crtl+space then choice the 1st option and pass the url */
		
		driver.navigate().to(new URL("https://www.linkedin.com/feed/"));
		
	}

}
