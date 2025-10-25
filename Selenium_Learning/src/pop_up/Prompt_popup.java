package pop_up;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Prompt_popup {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_prompt");
		
		driver.switchTo().frame("iframeResult");
		
		//inspect try it button 
		driver.findElement(By.xpath("//button[text()='Try it']")).click();
		
		Alert promptpopup = driver.switchTo().alert();
		
		promptpopup.sendKeys("Subhashree");
		Thread.sleep(2000);
		promptpopup.accept();
		
	}

}
