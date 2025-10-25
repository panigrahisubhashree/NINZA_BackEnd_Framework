package Locators;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUseClassNameLocator {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.instagram.com/");
		Thread.sleep(2000);
		
		//driver.findElement(By.className("_aa4b _add6 _ac4d _ap35")).sendKeys("subhashree@panigrahi")
		
		driver.get("https://demowebshop.tricentis.com/tricentis");
		Thread.sleep(2000);
		
		driver.findElement(By.linkText("Log in")).click();
		Thread.sleep(1000);
		
		//here class name given in "email" format so we are checking whether it will give result or not but class name can't work for alphanumeric value
		driver.findElement(By.className("email")).sendKeys("subhashreepanigrahi@gmail.com");
		

	}

}
