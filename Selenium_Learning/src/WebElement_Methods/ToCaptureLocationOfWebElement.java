package WebElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToCaptureLocationOfWebElement {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.zeptonow.com/");
		Thread.sleep(4000);
		
		Point Location = driver.findElement(By.xpath("//button[@type='button']")).getLocation();
		Thread.sleep(4000);
		
		System.out.println(Location);
		System.out.println(Location.getX());
		System.out.println(Location.getY());

	}

}
