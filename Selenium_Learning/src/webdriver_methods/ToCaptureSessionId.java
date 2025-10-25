package webdriver_methods;

import org.openqa.selenium.chrome.ChromeDriver;

public class ToCaptureSessionId {

	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/");
		
		//to capture session id
		
		String parentID = driver.getWindowHandle();
		
		System.out.println(parentID); //3BB9E1B18292758D1B9A13BD0405508F
		

	}

}
