package webdriver_methods;

import org.openqa.selenium.chrome.ChromeDriver;

public class ToCaptureSourceCode {

	public static void main(String[] args) {
	
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://chatgpt.com/");
		
		//To capture source code of the webpage
		
		//String srscode = driver.getPageSource();
		
		//System.out.println(srscode);

	}

}
