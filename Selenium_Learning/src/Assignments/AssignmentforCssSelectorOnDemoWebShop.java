package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentforCssSelectorOnDemoWebShop {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		driver.findElement(By.linkText("Register")).click();
		Thread.sleep(2000);
		
		//click on female button of register page
		driver.findElement(By.cssSelector("input[id='gender-female']")).click();
		Thread.sleep(2000);
		
		//enter firstname by using cssSelector 
		driver.findElement(By.cssSelector("input[name='FirstName']")).sendKeys("Roma");
		Thread.sleep(2000);
		
		//enter lastname by using cssSelector
		driver.findElement(By.cssSelector("input[name='LastName']")).sendKeys("Panigrahi");
		Thread.sleep(2000);
		
		//enter email by using cssSlector
		driver.findElement(By.cssSelector("input[name='Email']")).sendKeys("romapanigrahi12@gmail.com");
		Thread.sleep(2000);
		
		//enter password  by using cssSelector
		driver.findElement(By.cssSelector("input[name='Password']")).sendKeys("roma@123");
		Thread.sleep(2000);
		
		//enter confirm password by using cssSelector
		driver.findElement(By.cssSelector("input[name='ConfirmPassword']")).sendKeys("roma@123");
		Thread.sleep(2000);
		
		//click on register button 
		driver.findElement(By.cssSelector("input[name='register-button']")).click();
		Thread.sleep(2000);
	}

}
