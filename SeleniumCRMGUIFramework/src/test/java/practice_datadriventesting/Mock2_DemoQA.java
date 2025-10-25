package practice_datadriventesting;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Mock2_DemoQA {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://demoqa.com/");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500)");
		driver.findElement(By.xpath("//div[@class='card-body']/..//h5[text()='Alerts, Frame & Windows']")).click();
		driver.findElement(By.xpath("//span[text()='Browser Windows']")).click();
		
		driver.findElement(By.id("messageWindowButton")).click();
		
		
		
		String parentid = driver.getWindowHandle();
		Set<String> all_id = driver.getWindowHandles();
		
		for(String id: all_id) {
			driver.switchTo().window(id);
	       
		}
		WebElement body = driver.findElement(By.xpath("(//body)"));
	    body.getText();
	}

}
