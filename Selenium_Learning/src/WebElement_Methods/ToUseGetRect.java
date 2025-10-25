package WebElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUseGetRect {

	public static void main(String[] args) throws InterruptedException {
	
 
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.instagram.com/");
		Thread.sleep(1000);
		
		Rectangle Rect = driver.findElement(By.xpath("//button[@type='submit']")).getRect();
		System.out.println(Rect.getHeight());
		System.out.println(Rect.getWidth());
		System.out.println(Rect.getX());
		System.out.println(Rect.getY());

		

	}

}
