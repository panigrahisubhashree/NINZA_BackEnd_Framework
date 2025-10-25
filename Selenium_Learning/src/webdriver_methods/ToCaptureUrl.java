package webdriver_methods;

import org.openqa.selenium.chrome.ChromeDriver;

public class ToCaptureUrl {

	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		
	//To capture url of the webpage
		//String urlofthewebpage = driver.getCurrentUrl();
		//System.out.println(urlofthewebpage);
		
		String captureurl = driver.getCurrentUrl();
		
		System.out.println(captureurl);
	}

}
