import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practise1 {

	public static void main(String[] args) throws InterruptedException {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.woodenstreet.com/");
		
		for(; ;) {
			try {
		driver.findElement(By.xpath("//img[@alt='modal-close-img']")).click();
			}
			catch(Exception e) {
				Thread.sleep(3000);
			}
			List<WebElement> store = driver.findElements(By.xpath("//ul[@class='style_headerMenu__YKf8q ']"));
			
			for(WebElement Element:store ) {
				System.out.println(Element.getText());
			}
		}
		
	}
}
