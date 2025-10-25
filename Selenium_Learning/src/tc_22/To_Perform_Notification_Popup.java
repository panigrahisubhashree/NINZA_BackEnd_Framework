package tc_22;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class To_Perform_Notification_Popup {

	public static void main(String[] args) {

		
		
		ChromeOptions options = new ChromeOptions();
		
		options.addArguments("--disable-arguments");
		
        WebDriver driver = new ChromeDriver(options);
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.easemytrip.com/");
	}

}
