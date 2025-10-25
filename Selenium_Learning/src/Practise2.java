import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practise2 {

	public static void main(String[] args) {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.actitime.com/");
		
		WebElement tryfreeelement = driver.findElement(By.linkText("Try actiTIME for Free"));
		
		System.out.println(tryfreeelement.getCssValue("background-color"));
		System.out.println(tryfreeelement.getCssValue("font-size"));
		
		
	}

}
