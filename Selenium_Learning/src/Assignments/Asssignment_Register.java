package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Asssignment_Register {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/login");
		
		driver.findElement(By.className("ico-register")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.id("gender-female")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.id("FirstName")).sendKeys("Subhashree");
		Thread.sleep(1000);
		
		driver.findElement(By.id("LastName")).sendKeys("Panigrahi");
		Thread.sleep(1000);
		
		driver.findElement(By.id("Email")).sendKeys("subhashreepanigrahi@gmail.com");
		Thread.sleep(1000);
		
		driver.findElement(By.id("Password")).sendKeys("subhashree");
		Thread.sleep(1000);
		
		driver.findElement(By.id("ConfirmPassword")).sendKeys("subhashree");
		Thread.sleep(1000);
		
		driver.findElement(By.id("register-button")).click();
		
		

	}

}
