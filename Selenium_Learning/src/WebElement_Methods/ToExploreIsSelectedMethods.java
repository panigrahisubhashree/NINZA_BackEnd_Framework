package WebElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToExploreIsSelectedMethods {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		WebElement Radiobutton = driver.findElement(By.id("pollanswers-1"));
		//before selecting radiobutton
		System.out.println(Radiobutton.isSelected());
		
		//after clicking radio button
		
		System.out.println(Radiobutton.isSelected());

	}

}
