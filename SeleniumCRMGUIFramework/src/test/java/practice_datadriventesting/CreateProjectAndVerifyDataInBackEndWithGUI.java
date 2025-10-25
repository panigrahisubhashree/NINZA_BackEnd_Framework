package practice_datadriventesting;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import com.mysql.cj.jdbc.Driver;

public class CreateProjectAndVerifyDataInBackEndWithGUI {

	public static void main(String[] args) throws SQLException {
	
		String projectName = "snabhphat";
		WebDriver driver = new ChromeDriver();
		driver.get("http://49.249.28.218:8091/");
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[text()='Sign in']")).click();
		
		driver.findElement(By.linkText("Projects")).click();
		
		driver.findElement(By.xpath("//span[text()='Create Project']")).click();
		
		driver.findElement(By.name("projectName")).sendKeys("HP");
		driver.findElement(By.name("createdBy")).sendKeys("subhashree");
		
		Select sel = new Select(driver.findElement(By.name("status")));
		
		sel.selectByVisibleText("On Going");
		
		driver.findElement(By.xpath("//input[@value='Add Project']")).click();
		
		//verify the project in Backend using jdbc
		boolean flag = false;
		Driver driverRef = new Driver();
		DriverManager.registerDriver(driverRef);
		
		Connection conn = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninza_hrm","root","root");

		Statement stat = conn.createStatement();
		ResultSet resultset = stat.executeQuery("select * from project");
		while(resultset.next()) {
			String actprojectname = resultset.getString(4);
			
		if(projectName.equals(actprojectname)) {
			flag=true;
			System.out.println(projectName +"is availabe DB == pass");
		}
		}
		if(flag==false) {
			System.out.println(projectName +"is not availabe DB == FAIL");
		}
	}

}
