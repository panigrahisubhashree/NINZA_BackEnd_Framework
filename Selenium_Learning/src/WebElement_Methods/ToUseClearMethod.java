package WebElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUseClearMethod {

	public static void main(String[] args) throws InterruptedException {
	
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demo.vtiger.com/vtigercrm/");
		Thread.sleep(1000);
		
		//enter username after clearing existing data
		WebElement usernameTextfield = driver.findElement(By.id("username"));
		usernameTextfield.clear();
		Thread.sleep(2000);
		usernameTextfield.sendKeys("subhashree@gmail.com");
		
		//enter password after clearing existing data
		WebElement passwordTextfield = driver.findElement(By.id("password"));
		passwordTextfield.clear();
		Thread.sleep(1000);
		passwordTextfield.sendKeys("subhashree123");
		
		//click on login button
		driver.findElement(By.xpath("//button[@type='submit']")).submit();

	}

}
