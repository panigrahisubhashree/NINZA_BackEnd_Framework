package webdriver_methods;

import org.openqa.selenium.chrome.ChromeDriver;

public class ToQuitMethod {

	public static void main(String[] args) throws InterruptedException {
	
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://chatgpt.com/");
		
		Thread.sleep(3000);

		driver.quit(); //To quit the webpage
	}

}
 
