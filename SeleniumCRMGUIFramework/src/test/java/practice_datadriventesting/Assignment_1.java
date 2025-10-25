 package practice_datadriventesting;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Assignment_1 {

	public static void main(String[] args) throws IOException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		//path for book link
		driver.findElement(By.partialLinkText("Books")).click();
		//path for 1st book
		driver.findElement(By.linkText("Computing and Internet")).click();
		//path for add to cart
		driver.findElement(By.id("add-to-cart-button-13")).click();
		//path to go back to book link
		driver.findElement(By.partialLinkText("Books")).click();
		//path for 2nd book 
		driver.findElement(By.linkText("Fiction")).click();
		//path for add to cart
		driver.findElement(By.id("add-to-cart-button-45")).click();
		//path for 3rd book
		driver.findElement(By.linkText("Health Book")).click();
		//path for add to cart
		driver.findElement(By.id("add-to-cart-button-22")).click();
		
		//path for shopping cart
		driver.findElement(By.linkText("Shopping cart")).click();
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		File TEMP = ts.getScreenshotAs(OutputType.FILE);
		File src = new File(".\\src\\test\\java\\screenshots\\demowebshop_addtocart.png");
		FileHandler.copy(TEMP, src);
		
		driver.quit();
		
		
	}

}
