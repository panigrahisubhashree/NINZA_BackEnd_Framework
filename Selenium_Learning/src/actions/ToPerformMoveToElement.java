package actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ToPerformMoveToElement {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.flipkart.com/");
		
		//identify electronics path
		WebElement electronicsElement = driver.findElement(By.xpath("//span[text()='Electronics']"));
		
		//perform action class
		Actions action = new Actions(driver);
		action.moveToElement(electronicsElement).perform();
		

	}

}
