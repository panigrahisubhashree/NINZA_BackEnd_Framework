package WebElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToCaptureSizeOfWebElement {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.zeptonow.com/");
		Thread.sleep(3000);
		
		Dimension sizeoflogin = driver.findElement(By.xpath("//button[@type='button']")).getSize();
		Thread.sleep(3000);
		System.out.println(sizeoflogin);
		System.out.println(sizeoflogin.getHeight());
		System.out.println(sizeoflogin.getWidth());

	}

}
