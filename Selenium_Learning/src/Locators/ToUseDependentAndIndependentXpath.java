package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUseDependentAndIndependentXpath {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.shoppersstack.com/");
		Thread.sleep(60000);
		
		driver.findElement(By.xpath("//a[@id='women']")).click();
		Thread.sleep(60000);
		
		driver.findElement(By.xpath("//span[text()='forever21']/../..//button[@type='button']")).click();
		Thread.sleep(1000);


	}

}
