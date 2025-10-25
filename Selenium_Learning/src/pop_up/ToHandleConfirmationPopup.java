package pop_up;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToHandleConfirmationPopup {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://licindia.in/");
		
		//close ad 
		driver.findElement(By.xpath("//button[text()='Close']")).click();
		
		//click on login 
		
		driver.findElement(By.xpath("//a[@title='Login']")).click();
		
		//handle confirmationpopup
		Alert confirmationpopup = driver.switchTo().alert();
		
		confirmationpopup.accept();
		
		//confirmationpopup.dismiss();
		
		Thread.sleep(2000);
		driver.quit();
		
		
		
		
	}

}
