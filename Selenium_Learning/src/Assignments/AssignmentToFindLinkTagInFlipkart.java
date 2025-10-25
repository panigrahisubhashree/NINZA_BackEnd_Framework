package Assignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentToFindLinkTagInFlipkart {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/");
		Thread.sleep(1000);
		
		List<WebElement> LINK = driver.findElements(By.tagName("link"));
		System.out.println(LINK.size());

	}

}

//INTERVIEW QUESTION COUNT NO OF LINKS AVAILABLE IN FLIPKART PAGE