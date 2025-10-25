package practice_datadriventesting;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assignment_4 {

	public static void main(String[] args) throws InterruptedException {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.clinique.in/");
		
		WebElement skincare = driver.findElement(By.partialLinkText("Skincare"));
		
		Actions action = new Actions(driver);
		action.moveToElement(skincare).perform();
		
		
		List<WebElement> allproducts = driver.findElements(By.xpath("//a[contains(text(),'Skincare')]/following-sibling::a"));

		
 		for(WebElement Element:allproducts ) {
 			
 			System.out.println(Element.getText());
 		}
	
	}
}

