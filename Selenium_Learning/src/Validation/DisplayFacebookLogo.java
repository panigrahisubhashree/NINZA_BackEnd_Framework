package Validation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DisplayFacebookLogo {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);

		boolean logo = driver.findElement(By.xpath("//img[@alt='Facebook']")).isDisplayed();

		System.out.println(logo);

		if (logo == true) {
			System.out.println("facebook logo is displayed");
		} else {
			System.out.println("not displayed");
		}
	}

}
