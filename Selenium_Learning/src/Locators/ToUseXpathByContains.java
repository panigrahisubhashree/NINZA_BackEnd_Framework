package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUseXpathByContains {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/login");
		Thread.sleep(1000);
		
		//click on login link
		driver.findElement(By.linkText("Log in")).click();
		Thread.sleep(1000);
		
		//click on login button
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		Thread.sleep(1000);
		
		//capture error msg
		String STOREMSG = driver.findElement(By.xpath("//span[contains(text(),'errors ')]")).getText();
		System.out.println(STOREMSG);
		
		
		
		
		
		

	}

}
