package pop_up;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Hidden_division_popup {

	public static void main(String[] args) {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.makemytrip.com/flights/?cmp=SEM|D|DF|B|Route|Grouped|Route-Top40_DT|DF_Mixed|Mixed|RSA&ef_id=:G:s");
		
		//write path to close the ad
		driver.findElement(By.xpath("//span[@data-cy='closeModal']")).click();
		
		//write path for click on depature
		driver.findElement(By.xpath("//span[text()='Departure']")).click();
		
		for(; ;) {
			
			try {
				driver.findElement(By.xpath("//div[text()='November 2025']/../..//p[text()='7']")).click();
				break;
			}
	catch(Exception e){
		driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();
		
			}
			
		
		}

		driver.quit();
	}

}
