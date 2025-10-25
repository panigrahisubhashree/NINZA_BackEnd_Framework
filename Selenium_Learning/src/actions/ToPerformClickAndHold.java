package actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ToPerformClickAndHold {

	public static void main(String[] args) throws InterruptedException {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://yonobusiness.sbi/login/yonobusinesslogin");
		
		driver.findElement(By.id("password")).sendKeys("123654789");
		
		WebElement eyeicon = driver.findElement(By.xpath("//div[@tabindex='0']"));
		
		//to use actions class
		Actions action = new Actions(driver);
		action.clickAndHold(eyeicon).perform();
		
		Thread.sleep(5000);
		
		//perform release after click and hold action 
		action.release(eyeicon).perform();
		
		
		
	}

}
