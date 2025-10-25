package javascript_executor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToPerformWindowScrolling {

	public static void main(String[] args) throws InterruptedException {
	
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//driver.get("https://www.selenium.dev/");
		
		//window scrolling
		
		JavascriptExecutor js = (JavascriptExecutor)driver; //typecasting done because we are trying to access javascriptexecutor by using webdriver
		
		///website->inspect->go to console ->remove unnessary things then type - window.scrollby(int x, int y)
	/*	js.executeScript("window.scrollBy(0,1000)"); //1st time // scrolling vertically
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0,1000)"); //2nd time
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(500,0)"); *///3rd time // scrolling horizontally 
		
		
		
		///window scrolling by using scrollTo -- it is fixed movement once you give any value then it will be fixed  cordinate
      /*  js.executeScript("window.scrollTo(0,1000)"); //1st time // scrolling vertically
		
		Thread.sleep(2000);
		
		js.executeScript("window.scrollTo(0,1500)");*///2nd time
		
		
		
		///window scrolling by using scrollintoview(boolean)
		driver.get("https://www.worldometers.info/geography/flags-of-the-world/");
		WebElement indianflag = driver.findElement(By.xpath("//img[@alt='India']"));
		js.executeScript("arguments[0].scrollIntoView(true)", indianflag);
		//true->webElement will be view on the top of the webpage
		//false->webElement will be view below the webpage
		
		
		
		
		

	}

}
