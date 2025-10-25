package practice_datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SampleDataDrivenTesting {

	public static void main(String[] args) throws IOException {
	
	FileInputStream fis = new FileInputStream("C:\\Users\\avishmish\\OneDrive\\Desktop\\commondata.properties");
	
	Properties pObj = new Properties();
	pObj.load(fis);
	
	String BROWSER = pObj.getProperty("browser");
	String URL = pObj.getProperty("url");
	String USERNAME = pObj.getProperty("username");
    String PASSWORD = pObj.getProperty("password");
    
    Scanner s = new Scanner(System.in);
    System.out.println("Enter The Browser");
    String browser = s.nextLine();
   
      
    WebDriver driver = null;
    if(BROWSER.equals("chrome")) {
    	driver= new ChromeDriver();
    }elseif(BROWSER.equals("firefox"));{
    	driver = new FirefoxDriver();
    }elseif(BROWSER.equals("edge"));{
    	driver= new EdgeDriver();
    }
    
    driver = new ChromeDriver();
    driver.get(URL);
    
    driver.findElement(By.name("user_name")).sendKeys(USERNAME);
    driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
    driver.findElement(By.id("submitButton")).click();
    
    driver.findElement(By.linkText("Organizations")).click();
    
    
    
	
	
	
	
	
	
	
	}

	private static void elseif(boolean equals) {
		// TODO Auto-generated method stub
		
	}

}
