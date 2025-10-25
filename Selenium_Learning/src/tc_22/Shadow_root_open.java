package tc_22;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Shadow_root_open {

	public static void main(String[] args) throws InterruptedException {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://demoapps.qspiders.com/ui/shadow?sublist=0");
		
		driver.findElement(By.xpath("//section[contains(text(),'Shadow Root Elements')]")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//section[contains(text(),'Shadow Root')])[2]")).click();
		
		SearchContext shadow_host = driver.findElement(By.xpath("//form/div[1]")).getShadowRoot();
		
		shadow_host.findElement(By.cssSelector("input[type='text'")).sendKeys("subhashree panigrahi");
		
		SearchContext shadow_root_password = driver.findElement(By.xpath("//form/div[2]")).getShadowRoot();
		
		shadow_root_password.findElement(By.cssSelector("input[type='text']")).sendKeys("subhashree123");
	
		
		

	}

}
