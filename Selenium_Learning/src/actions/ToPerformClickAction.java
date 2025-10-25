package actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ToPerformClickAction {

	public static void main(String[] args) {
	
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://demowebshop.tricentis.com/");
		
		//write xpath for search button
		WebElement searchbutton = driver.findElement(By.xpath("//input[@value='Search']"));
		
		//for click action we created Actions class object
		Actions action = new Actions(driver);
		action.click(searchbutton).perform();//perform() is mandatory action for every step.

	}

}
