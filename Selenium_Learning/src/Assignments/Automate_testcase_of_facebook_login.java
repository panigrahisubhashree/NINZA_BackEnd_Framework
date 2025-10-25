package Assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Automate_testcase_of_facebook_login {

	public static void main(String[] args) {
	
		//expected data
		String expectedloginpageTitle = "Facebook – log in or sign up";
		String expectedusername = "subhashree@gmail.com";
		String expectedpassword = "subhashree@123";
		
		//step 1- open browser
		WebDriver driver = new ChromeDriver();
		System.out.println("browser got launched");
		driver.manage().window().maximize();
		System.out.println("browser got maximised");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//step 2- enter the url
		driver.get("https://www.facebook.com/");
		String actualloginpageTitle = driver.getTitle();
		if(actualloginpageTitle.equals(actualloginpageTitle)) {
			System.out.println("Successfully navigated to facebook loginpage");
		}else {
			System.out.println("Failed to navigate to facebook loginpage");
		}
		
		//step 3-enter username into usernametextfield	
		WebElement usernametextfield = driver.findElement(By.id("email"));
		usernametextfield.clear();
		usernametextfield.sendKeys(expectedusername);
		String actualusername = usernametextfield.getAttribute("value");
		if(actualusername.equals(expectedusername)) {
			System.out.println("Username textfield successfully accepted data");
		}else {
			System.out.println("Username textfield failed to accept data");
			
		}
		
		//step 4- click on password into password textfield
		WebElement passwordtextfield = driver.findElement(By.id("pass"));
		passwordtextfield.clear();
		passwordtextfield.sendKeys(expectedpassword);
		String actualpassword = passwordtextfield.getAttribute("value");
		if(actualpassword.equals(expectedpassword)) {
			System.out.println("passwordtextfield successfully accepted data");
		}else {
			System.out.println("passwordtextfield failed to accept data");
		}
		
		//set 5- click on loginbutton
		WebElement loginbutton = driver.findElement(By.xpath("//button[@name='login']"));
		loginbutton.click();
		System.out.println("Navigated successfully to Homepage");
		
		//step6- close the browser
		System.out.println("Browser got closed successfully");
		driver.quit();
		
		

	}

}
