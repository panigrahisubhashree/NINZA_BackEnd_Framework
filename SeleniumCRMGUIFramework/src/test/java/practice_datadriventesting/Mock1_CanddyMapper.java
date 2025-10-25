package practice_datadriventesting;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Mock1_CanddyMapper {

	public static void main(String[] args) {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://candymapper.com/");
		
		driver.findElement(By.id("popup-widget307423-close-icon")).click();
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,1000)");
		WebElement Frame = driver.findElement(By.id("iframe-undefined10"));
		driver.switchTo().frame(Frame);
		System.out.println("hi");
		WebElement CountryDropDown = driver.findElement(By.name("tCounty"));
	
		
		Select dropdown = new Select(CountryDropDown);
		dropdown.selectByContainsVisibleText("Cambridgeshire");	
		
		

	}

	}



