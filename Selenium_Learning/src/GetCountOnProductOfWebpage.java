import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetCountOnProductOfWebpage {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.com/");
		Thread.sleep(1000);
		
		 List<WebElement> products = driver.findElements(By.xpath("//img[contains(text(),'_fluid-quad-image')]"));

		System.out.println("number of products: "+ products.size());
	}

}
