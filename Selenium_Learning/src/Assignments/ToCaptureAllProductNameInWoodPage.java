package Assignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToCaptureAllProductNameInWoodPage {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.woodenstreet.com/");
		
		for(; ;) {
		
			try {
	
			driver.findElement(By.xpath("//img[@alt='modal-close-img']")).click();
			  break;
			}
			catch(Exception e) {
				Thread.sleep(3000);
			}
			
		}
		List<WebElement> navigateElement = driver.findElements(By.xpath("//ul[@class='style_headerMenu__YKf8q ']/li"));
		
		for(WebElement element:navigateElement) {
			System.out.println(element.getText());
		}
		driver.quit();
	}

   
	}


