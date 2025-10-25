package Assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WithoutDrowndownTryToEnterValue {

	public static void main(String[] args) {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		
		driver.findElement(By.id("day")).sendKeys("7");
		
		driver.findElement(By.id("month")).sendKeys("Dec");
		
		driver.findElement(By.id("year")).sendKeys("1996");
		

	}

}
