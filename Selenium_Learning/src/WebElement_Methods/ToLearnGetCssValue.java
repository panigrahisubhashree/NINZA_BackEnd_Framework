package WebElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetCssValue {

	public static void main(String[] args) throws InterruptedException {
	
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.actitime.com/");
		Thread.sleep(1000);
		
		WebElement tryfreeElement = driver.findElement(By.linkText("Try actiTIME for Free"));
		
		
		System.out.println(tryfreeElement.getCssValue("border-radius"));
		System.out.println(tryfreeElement.getCssValue("font-size"));
		System.out.println(tryfreeElement.getCssValue("font-family"));
		System.out.println(tryfreeElement.getCssValue("background-color"));
		

	}

}
