 package Locators;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUseNameIdLocator {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.instagram.com/");
		Thread.sleep(2000);
		
		//enter username 
		driver.findElement(By.name("username")).sendKeys("subhashree@gmail.com");
		Thread.sleep(2000);
		
		//enter password 
		driver.findElement(By.name("password")).sendKeys("subhashree123");
		
		

	}

}
