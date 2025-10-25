package practice_datadriventesting;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Mock5_TestAutomationPractice_Blogspot {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,1200)");
		
		WebElement dragme = driver.findElement(By.xpath("//p[text()='Drag me to my target']"));
		WebElement drophere = driver.findElement(By.xpath("//p[text()='Drop here']"));
		
		Actions action = new Actions(driver);
		action.dragAndDrop(dragme, drophere).perform();
		
		driver.findElement(By.id("singleFileInput")).sendKeys("C:\\Users\\avishmish\\OneDrive\\Desktop\\Subhashree Panigrahi's Cirricullum Vitae.pdf");
		
		js.executeScript("window.scrollBy(0,1000)");
		driver.findElement(By.id("comboBox")).sendKeys("Item 10");
	
	
	
		
		
		
		
		
	}

}
