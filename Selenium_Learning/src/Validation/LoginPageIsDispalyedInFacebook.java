package Validation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPageIsDispalyedInFacebook {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);

		boolean loginpage = driver.findElement(By.xpath("//button[@name='login']")).isDisplayed();

		System.out.println(loginpage);

		if (loginpage == true) {
			System.out.println("facebook loginpage is displayed");
		} else {
			System.out.println("not displayed");
		}

	}

}
