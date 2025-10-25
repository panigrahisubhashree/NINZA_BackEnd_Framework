package Validation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AnotherwayOfValidationLoginPageOfFacebook {

	public static void main(String[] args) {
		
		String Expected_title = "Facebook – log in or sign up";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		String actualtitle = driver.getTitle();
		System.out.println(actualtitle);
		
		if(Expected_title.equals(actualtitle)) {
			System.out.println("facebook login page is displayed");
		}
		else
		{
			System.out.println("facebook login page is not displayed");
		}
	}

}
