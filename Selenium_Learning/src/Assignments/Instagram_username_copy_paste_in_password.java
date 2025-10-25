package Assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Instagram_username_copy_paste_in_password {

	public static void main(String[] args) {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.instagram.com/");

		WebElement username = driver.findElement(By.xpath("//input[@name='username']"));
		
		username.sendKeys("subhashree");
		
		username.sendKeys(Keys.CONTROL+"a");
		username.sendKeys(Keys.CONTROL+"c");
		
		WebElement password = driver.findElement(By.xpath("//input[@name='password']"));
		
		password.sendKeys(Keys.CONTROL+"v");
	}

}
