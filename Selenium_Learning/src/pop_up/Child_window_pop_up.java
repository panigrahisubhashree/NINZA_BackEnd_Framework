package pop_up;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Child_window_pop_up {

	public static void main(String[] args) {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.dream11.com/");
		
		
		//click on parent id
		String parentid = driver.getWindowHandle();
		
		//click on about us
		driver.findElement(By.linkText("About Us")).click();
		
		//capture all ids
		Set<String> allids = driver.getWindowHandles();
		allids.remove(parentid);
		
		//foreach
		for(String id:allids ) {
			driver.switchTo().window(id);
		}
		
		//to click on dream responsiblity
		driver.findElement(By.linkText("Dream Responsibly")).click();
	}

}
