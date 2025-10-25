package practice_datadriventesting;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Mock3_Clinique_in {

	public static void main(String[] args) {


		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.clinique.in/");
		
		//driver.findElement(By.id("dismissBtn")).click();
		
		driver.findElement(By.xpath("(//*[local-name()='svg'])[7]")).click();

	}

}

//element not interactable