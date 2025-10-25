package tc_22;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Auto_Suggestion_DropDown {

	public static void main(String[] args) throws InterruptedException {
	
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://demowebshop.tricentis.com/search?q=comp");
		
		driver.findElement(By.id("small-searchterms")).sendKeys("compu");
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("(//a[contains(text(),'Build your own computer')])[1]")).click();
		
		Thread.sleep(2000); 
		driver.quit();
	
	
	
	
	
	}

}
