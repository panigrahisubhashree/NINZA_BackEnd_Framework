package iframe;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dream11 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.dream11.com/");
		
		//to handle frame by using index
		//driver.switchTo().frame(0);
		
		//to handle frame by string name or id
		//driver.switchTo().frame("send-sms-iframe");
		
		
		//to handle frame using  WebElement 
		WebElement iframes = driver.findElement(By.xpath("//iframe[@title='Iframe Example']"));
		driver.switchTo().frame(iframes);
		driver.findElement(By.id("regEmail")).sendKeys("7684879100");
		
		//to switch back 
		//driver.switchTo().parentFrame();
		driver.switchTo().defaultContent();
		
		//click on about us
		driver.findElement(By.linkText("About Us")).click();

	}

}
