package Assignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TocaptureAllProductsFromJioMart {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.jiomart.com/");
		
		List<WebElement> AllProducts = driver.findElements(By.xpath("//ul[@class='header-nav-l1 custom-scrollbar']/li/a"));

		for(WebElement Element:AllProducts) {
			
			System.out.println(Element.getText());
		}
	}

}
