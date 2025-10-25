package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Id_locator {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		
		//Enter Username
		
		driver.findElement(By.id("email")).sendKeys("subhashree@gamil.com");
		Thread.sleep(2000);
		
		//enter password
		
		driver.findElement(By.id("pass")).sendKeys("155872");
		Thread.sleep(2000);
		
		
		
	}

}
