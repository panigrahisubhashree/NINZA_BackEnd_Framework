package pop_up;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToHanleAlertPopups {

	public static void main(String[] args) throws InterruptedException {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://netbanking.hdfcbank.com/netbanking/");
		
		driver.switchTo().frame("login_page");
		driver.findElement(By.linkText("CONTINUE")).click();
		
		//to handle alert popup
		Alert alertpopup = driver.switchTo().alert();
		
		System.out.println(alertpopup.getText());
		
		alertpopup.accept();// dismiss() also works on ok button 
		
		Thread.sleep(2000);
		
		driver.quit();
		
	
		
		
		

	}

}
