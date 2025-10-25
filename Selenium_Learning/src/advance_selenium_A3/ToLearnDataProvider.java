package advance_selenium_A3;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ToLearnDataProvider {

	@DataProvider(name = "cred")
	public String [][] toSendData(){
		String[][] data = {{ "subhashree@gmail.com","subhashree123@"},
				{"avish@gmail.com", "avish@123"},
				{"kabita@gmail.com","kabita@123"}};
		return data;
		}
	@Test(dataProvider = "cred")
	public void testcase(String username, String password) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.facebook.com/");
		driver.findElement(By.id("email")).sendKeys(username);
		driver.findElement(By.id("pass")).sendKeys(password);
	}
	}

