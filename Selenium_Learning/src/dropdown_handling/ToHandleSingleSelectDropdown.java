package dropdown_handling;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ToHandleSingleSelectDropdown {

	public static void main(String[] args) throws InterruptedException {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		
		//identify dropdown
		WebElement daydropdown = driver.findElement(By.id("day"));
		WebElement monthdropdown = driver.findElement(By.id("month"));
		WebElement yeardropdown = driver.findElement(By.id("year"));
		
		//to handle use select class
		Select dayselect = new Select(daydropdown);//day
		Select monthselect = new Select(monthdropdown);//month
		Select yearselect = new Select(yeardropdown);//year
		
		
		dayselect.selectByIndex(6);//day
		monthselect.selectByValue("12");//month
		yearselect.selectByVisibleText("1996");//year
		
		//to check whether dropdown is single select or multiselect
		System.out.println(dayselect.isMultiple());
		System.out.println(monthselect.isMultiple());
		System.out.println(yearselect.isMultiple());
		
		
		//to capture all option in dropdown
		List<WebElement> allmonths = monthselect.getOptions();
		for(WebElement month:allmonths) {
			System.out.println(month.getText());
			
			monthselect.selectByVisibleText(month.getText());
			Thread.sleep(2000);
			
		}
		
	
		
		
	}

}
