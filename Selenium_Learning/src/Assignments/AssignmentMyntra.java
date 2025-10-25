package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentMyntra {

	public static void main(String[] args) {
	
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.myntra.com/women");
		
		driver.findElement(By.linkText("Men")).click();
		
		// FEW WEBSITE DON'T AlLOW TO INSPECTION IN THAT CASE WE USE ctrl+shift+i to get all source code of the webpage.

	}

}
