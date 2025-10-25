package Assignments;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

public class Assignment_Globalsqa {

	public static void main(String[] args) throws IOException, InterruptedException {
	
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.globalsqa.com/draganddrop/#google_vignette");
		
		//move in to frame
		WebElement iframe = driver.findElement(By.xpath("//iframe[@class='demo-frame lazyloaded']"));
		driver.switchTo().frame(iframe);
		
		WebElement image1 = driver.findElement(By.xpath("//img[@alt='The peaks of High Tatras']"));
		WebElement image2 = driver.findElement(By.xpath("//img[@alt='The chalet at the Green mountain lake']"));
		
		WebElement trashbox = driver.findElement(By.id("trash"));
		
		Actions action = new Actions(driver);
		action.dragAndDrop(image1, trashbox).perform();
		action.dragAndDrop(image2, trashbox).perform();
		
		//back from frame
		driver.switchTo().defaultContent();
		
		String parent = driver.getWindowHandle();
		
		//click on cheatsheet
		driver.findElement(By.xpath("//li[@id='menu-item-6898']")).click();
		
		driver.switchTo().frame(17);
		 driver.findElement(By.xpath("//div[@id='creative']/../..//div[@class='btn skip']//div[@class='btn skip']")).click();
		
		//click on sql cheatsheet
		
		 
		driver.findElement(By.linkText("SQL Cheat Sheet")).click();
	   	
		
		
		Set<String> allids = driver.getWindowHandles();
	   	allids.remove(parent);
	   	for(String id : allids) {
	   		driver.switchTo().window(id);
	   	}
	   	
	   	//close the ads
	    //driver.findElement(By.xpath("//div[@id='dismiss-button']")).click();
	    //inspect sqlsheet img
	   	WebElement sheet = driver.findElement(By.xpath("//img[@loading='lazy'][1]"));
	   	
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(false)", sheet); 
		
        TakesScreenshot ts = (TakesScreenshot )driver;
		
		File temp= ts.getScreenshotAs(OutputType.FILE);
		
		File src = new File("./errorShots/global.png");
		
		FileHandler.copy(temp, src); 

		
		
		
		
		
		
		
		
		

	}

}
