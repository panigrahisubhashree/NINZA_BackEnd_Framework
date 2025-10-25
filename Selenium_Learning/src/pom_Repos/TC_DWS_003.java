package pom_Repos;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_DWS_003 {

	public static void main(String[] args) {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://demowebshop.tricentis.com/");
		
		HomePage_DemoWebShop hp = new HomePage_DemoWebShop(driver);
		hp.getLoginLink().click();
		
		Login_Page_DemoWebShop lp = new Login_Page_DemoWebShop(driver);
		lp.getEmailtextfield().sendKeys("subhashree123@gmail.com");
		lp.getPasswordtextfield().sendKeys("subhashree@123");
		lp.getLoginbutton().click();
		
		
	}

}
