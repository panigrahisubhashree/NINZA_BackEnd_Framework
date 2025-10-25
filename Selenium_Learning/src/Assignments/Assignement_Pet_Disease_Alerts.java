package Assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignement_Pet_Disease_Alerts {

	public static void main(String[] args) {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.naukri.com/");
		
		//click on register button
		driver.findElement(By.linkText("Register")).click();
		
		//enter full name
		driver.findElement(By.id("name")).sendKeys("Subhashree Panigrahi");
		
		//enter email
		driver.findElement(By.id("email")).sendKeys("ssshree124@gmail.com");
		
		//enter password
		driver.findElement(By.id("password")).sendKeys("subhashree@123");
		
		//enter mobile number
		driver.findElement(By.id("mobile")).sendKeys("7684879100");
		
		//click on i am experienced
		driver.findElement(By.xpath("//h2[contains(text(),'experienced')]")).click();
		
		
		
		//upload resume
		driver.findElement(By.id("resumeUpload")).sendKeys("C:\\Users\\avishmish\\OneDrive\\Desktop\\Subhashree Panigrahi's Cirricullum Vitae (1).pdf");
		
		driver.findElement(By.xpath("//i[@class='ico resman-icon resman-icon-check-box']")).click();
		
		

}
}
