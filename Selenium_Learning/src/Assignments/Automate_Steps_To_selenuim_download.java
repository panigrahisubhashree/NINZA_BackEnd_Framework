package Assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Automate_Steps_To_selenuim_download {

	public static void main(String[] args) {
	
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.selenium.dev/");
		
		driver.findElement(By.xpath("//span[text()='Downloads']")).click();
		
		WebElement releaselink = driver.findElement(By.linkText("releases"));
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		for(; ;) {
			try {
				releaselink.click();
				break;
			}
			catch(Exception e) {
				js.executeScript("arguments[0].scrollIntoView(true)", releaselink);
			}
		
		}
		driver.findElement(By.xpath("//span[text()='Selenium 4.12.0']")).click();
		
		driver.findElement(By.linkText("//a[text()='selenium-dotnet-4.12.1.zip']")).click();
		
	
		
	
		

	}


}
