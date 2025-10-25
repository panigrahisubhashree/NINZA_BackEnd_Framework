package javascript_executor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToHandleDisableElements {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.oracle.com/in/java/technologies/downloads/");
		
		//write path for download file
		
		driver.findElement(By.linkText("jdk-17.0.15_linux-aarch64_bin.tar.gz")).click();
		
		//write path 
		//without clickon checkbox also we can able to download the file (won't download but it will direct you to download page without clicking on checkbox)
		
		WebElement hiddenelement = driver.findElement(By.linkText("Download jdk-17.0.15_linux-aarch64_bin.tar.gz"));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		js.executeScript("arguments[0].click()", hiddenelement);

	}

}
