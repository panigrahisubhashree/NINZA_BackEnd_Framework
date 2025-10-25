package WebElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUseGetTagName {

	public static void main(String[] args) {
	
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.actitime.com/");
		
		String tagName = driver.findElement(By.linkText("Try actiTIME for Free")).getTagName();
		System.out.println(tagName);

	}

}
