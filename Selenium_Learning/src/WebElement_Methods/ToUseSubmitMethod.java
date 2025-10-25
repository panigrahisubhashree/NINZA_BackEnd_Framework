package WebElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUseSubmitMethod {

	public static void 
 pubkic (String[] args) throws InterruptedException {
	
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.instagram.com/");
		Thread.sleep(1000);
		
		//enter username
		driver.findElement(By.name("username")).sendKeys("subhashree@gmail.com");
		
		//enter password
		driver.findElement(By.name("password")).sendKeys("subhashree1234");
		
		//click on login button
		driver.findElement(By.xpath("//button[@type='submit']")).submit();
	}

}
