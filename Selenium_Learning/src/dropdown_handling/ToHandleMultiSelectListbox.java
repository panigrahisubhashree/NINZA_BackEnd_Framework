package dropdown_handling;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ToHandleMultiSelectListbox {

	public static void main(String[] args) {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://demoqa.com/select-menu");
		
		//identify listbox
		
		WebElement listbox = driver.findElement(By.id("cars"));
		
		//to handle listbox
		Select multiselect = new Select(listbox);
		
		//to check whether listbox is single or multi select 
		System.out.println(multiselect.isMultiple());
		
		//to select
		multiselect.selectByIndex(0);//volvo
		multiselect.selectByValue("audi");//audi
		
		//deselect
		//multiselect.deselectByIndex(0);
		//multiselect.deselectByValue("audi");
		multiselect.deselectAll();
	}

}
