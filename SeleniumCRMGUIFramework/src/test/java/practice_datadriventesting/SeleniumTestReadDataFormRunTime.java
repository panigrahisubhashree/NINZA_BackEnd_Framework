package practice_datadriventesting;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class SeleniumTestReadDataFormRunTime {
@Test
public void CreateOrgTest() throws FileNotFoundException, IOException, ParseException {
	JSONParser parser = new JSONParser();
	Object obj = parser.parse(new FileReader("C:\\Users\\avishmish\\OneDrive\\Desktop\\appcommondata.json"));
	
	JSONObject map = (JSONObject)obj;
	String URL = map.get("url").toString();
	String BROWSER = map.get("browser").toString();
	String USERNAME = map.get("username").toString();
	String PASSWORD = map.get("password").toString();
	
	Random random = new Random();
	int randomInt = random.nextInt(1000);
	
	FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\org.xlsx");
	Workbook wb = WorkbookFactory.create(fis);	
	Sheet sh = wb.getSheet("sheet1");
	Row row = sh.getRow(1);
	String orgname = row.getCell(2).toString()+randomInt;
	
	wb.close();
	
	WebDriver driver = null;
	if(BROWSER.equals("chrome")) {
		driver = new ChromeDriver();
	}else if(BROWSER.equals("firefox")){
		driver = new FirefoxDriver();
	} else if (BROWSER.equals("edge")){
		driver = new EdgeDriver();
	}else {
		driver = new ChromeDriver();
	}
	//login to application
	driver.get(URL);
	driver.findElement(By.name("user_name")).sendKeys(USERNAME);
	driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
	driver.findElement(By.id("submitButton")).click();
	
	
	//navigate to organization module
	driver.findElement(By.linkText("Organizations")).click();
	
	//click on create organization button
	driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
	
	//enter all details and create organization
	driver.findElement(By.name("accountname")).sendKeys(orgname);
	driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
	
	//logout
	Actions action = new Actions(driver);
	action.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
	driver.findElement(By.linkText("Sign Out")).click();
	
}


	
}

