package javascript_executor;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scroll_Bottom_Or_Top_WebPage {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.selenium.dev/");
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		//go to bottom of the page 
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		
		//go to top of the webpage
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");

	}

}
