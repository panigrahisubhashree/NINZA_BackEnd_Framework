package practice_datadriventesting;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class ExecuteSelectQueryTest {

	public static void main(String[] args) throws Throwable {
	 Connection conn=null;
	 try {
		 Driver driverRef = new Driver();
			DriverManager.registerDriver(driverRef);
			conn = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninza_hrm", "root", "root");
		    Statement stat = conn.createStatement();
		    ResultSet resultSet = stat.executeQuery("select * from project");
		    while(resultSet.next()) {
		    		System.out.println(resultSet.getString(1));
		    }
	 }catch (Exception e) {
	System.out.println("Exception handled");
	}finally {
		conn.close();
	}

	}

}
