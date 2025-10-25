package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentYoutube {

	public static void main(String[] args) throws InterruptedException {
	
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.youtube.com/");
		
		driver.findElement(By.name("search_query")).sendKeys("hanuman chalisa");
		
		driver.findElement(By.xpath("//button[@title='Search']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[contains(@title,'Rasraj Ji Maharaj ')]")).click();
		Thread.sleep(70000);
		
		driver.quit();
		
	}

}
