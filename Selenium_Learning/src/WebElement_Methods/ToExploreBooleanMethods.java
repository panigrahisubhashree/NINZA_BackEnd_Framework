package WebElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToExploreBooleanMethods {

	public static void main(String[] args) {
	
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.instagram.com/");
		
		//before entering data
		WebElement LoginButton = driver.findElement(By.xpath("//button[@type='submit']"));
		System.out.println(LoginButton.isDisplayed());
		System.out.println(LoginButton.isEnabled());
		
		System.out.println("==============================================");

		//after entering data
		driver.findElement(By.name("username")).sendKeys("subhashree@gmail.com");
		driver.findElement(By.name("password")).sendKeys("subhashree123");
		
		System.out.println(LoginButton.isDisplayed());
		System.out.println(LoginButton.isEnabled() );

	}

}
