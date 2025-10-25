package practise;

import org.openqa.selenium.chrome.ChromeDriver;

public class methods {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://chatgpt.com/"); // Navigate to the webpage of the application
		
		String storethetitle = driver.getTitle(); // To get title of the webpage of the application
		
		System.out.println(storethetitle); // print the title of the webpage of the application
		
		String storecurrenturl = driver.getCurrentUrl(); // store the current url of the webpage of the application
		
		System.out.println(storecurrenturl); // print current url of the webpage of the application
		
		String storesrscode = driver.getPageSource(); // store the source code of the application
		
		System.out.println(storesrscode); //print the source code of the application
		
		Thread.sleep(3000);
		
		driver.close();
		
		driver.quit();
		
		driver.manage().window().maximize(); // to maximize the webpage of the application
		
		driver.manage().window().minimize(); // to minimize the webpage of the application
		
		driver.manage().window().fullscreen(); // to make the webpage fullscreen
		
	
		
		
		

	}

}
