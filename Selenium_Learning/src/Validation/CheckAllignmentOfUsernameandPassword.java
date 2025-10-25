package Validation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckAllignmentOfUsernameandPassword {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");
		
		
		//username
		int x1 = driver.findElement(By.id("email")).getRect().getX();
		System.out.println(x1);
		
		//password
		int x2 = driver.findElement(By.id("pass")).getRect().getX();
		System.out.println(x2);
		
		if( x1==x2) {
			System.out.println("Username Textfield and Password Textfield Properly Alligned");
		}
		else {
			System.out.println("Username Textfield and Password Textfield not Properly Alligned");
		}

	}

}
