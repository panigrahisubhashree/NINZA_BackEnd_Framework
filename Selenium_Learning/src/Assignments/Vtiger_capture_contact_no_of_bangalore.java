package Assignments;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

public class Vtiger_capture_contact_no_of_bangalore {

	public static void main(String[] args) throws IOException {
	
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.vtiger.com/");
		
		WebElement company = driver.findElement(By.partialLinkText("Company"));
		
		Actions action = new Actions(driver);
		action.moveToElement(company).perform();
		
		 WebElement contactUs = driver.findElement(By.partialLinkText("Contact Us"));
		 
		 contactUs.click();
		 
		 //capture bangalore contact no and print 
		 
		WebElement contactNo = driver.findElement(By.xpath("(//h2[text()='Phone Sales & Support']/../..//div[@class='text-reset text-decoration-none'])[2]"));
		 
		 
		System.out.println(contactNo.getText());
	
		
		
		
		
		
		
	

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
