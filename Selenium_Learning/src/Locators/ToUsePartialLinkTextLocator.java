package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUsePartialLinkTextLocator {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/registerresult/1");
		Thread.sleep(1000);

		//click on Books
		driver.findElement(By.partialLinkText("Books")).click();
		Thread.sleep(1000);
		
		//click on computers
		driver.findElement(By.partialLinkText("Computers")).click();
	}

}
