 package Locators;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUseLinkedtextLocator {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/tricentis");
		Thread.sleep(2000);
	
		//enter linktext field since it is click function so here we use click()
		driver.findElement(By.linkText("Log in")).click();
		Thread.sleep(2000);

	}

}
