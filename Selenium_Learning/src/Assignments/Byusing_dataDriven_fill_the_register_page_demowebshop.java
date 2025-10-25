package Assignments;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Byusing_dataDriven_fill_the_register_page_demowebshop {

	public static void main(String[] args) throws IOException {
		
		FileInputStream fis = new FileInputStream("./Tastdata/assignment.properties");
		
		Properties prop = new Properties();
		
		prop.load(fis);
		String URL = prop.getProperty("url");
		String FIRSTNAME = prop.getProperty("firstname");
		String LASTAME = prop.getProperty("lastname");
		String EMAIL = prop.getProperty("email");
		String PASSWORD = prop.getProperty("password");
		String CONFIRMPASSWORD = prop.getProperty("confirmpassword");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get(URL);
		
		driver.findElement(By.id("FirstName")).sendKeys(FIRSTNAME);
		
		driver.findElement(By.id("LastName")).sendKeys(LASTAME);
		
		driver.findElement(By.id("Email")).sendKeys(EMAIL);
		
		driver.findElement(By.id("Password")).sendKeys(PASSWORD);
		
		driver.findElement(By.id("ConfirmPassword")).sendKeys(CONFIRMPASSWORD);
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
