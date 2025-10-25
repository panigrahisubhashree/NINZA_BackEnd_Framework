package dataDriven;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DataDrivenTesting_In_Demowebshop_using_Excel_Workbook {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
	
		FileInputStream fis = new FileInputStream("./Tastdata/assignment.xlsx");
		
		Workbook wb = WorkbookFactory.create(fis);
		
		
		String URL = wb.getSheet("Sheet1").getRow(0).getCell(0).toString();
		String FIRSTNAME = wb.getSheet("Sheet1").getRow(1).getCell(0).toString();
		String LASTNAME = wb.getSheet("Sheet1").getRow(2).getCell(0).toString();
		String EMAIL = wb.getSheet("Sheet1").getRow(2).getCell(0).toString();
		String PASSWORD = wb.getSheet("Sheet1").getRow(2).getCell(0).toString();
		String CONFIRMPASSWORD = wb.getSheet("Sheet1").getRow(1).getCell(0).toString();
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);
		driver.findElement(By.id("FirstName")).sendKeys(FIRSTNAME);
		driver.findElement(By.id("LastName")).sendKeys(LASTNAME);
		driver.findElement(By.id("Email")).sendKeys(EMAIL);
		driver.findElement(By.id("Password")).sendKeys(PASSWORD);
		driver.findElement(By.id("ConfirmPassword")).sendKeys(CONFIRMPASSWORD);
	}

}
