package practice_datadriventesting;

import static org.testng.Assert.fail;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.testng.annotations.Test;

import com.mysql.cj.jdbc.Driver;

public class SampleUnitTestToCheckProjectInBackEnd {
@Test
public void projectCheckTest() throws Throwable {
	Connection conn=null;
	try{
		String ExpectedData = "MS DHONI";
	boolean flag=false;
	Driver driverRef = new Driver();
	DriverManager.registerDriver(driverRef);
	DriverManager.getConnection(ExpectedData);
	conn = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninza_hrm", "root", "root");
    Statement stat = conn.createStatement();
    ResultSet resultSet = stat.executeQuery("select * from project");
    while(resultSet.next()) {
    	String actualprojectname = resultSet.getString(2);
    	if(ExpectedData.equals(actualprojectname)) {
    		flag=true;
    		System.out.println(ExpectedData+"is available==Pass");
    	}
    }
    if (flag==false) {
    	System.out.println(ExpectedData+"is not available==Fail");
    }}catch (Exception e) {
   System.out.println("Exception Handled");	}finally {
    conn.close();
   }
}
}
