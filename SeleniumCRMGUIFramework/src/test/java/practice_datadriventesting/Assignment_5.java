package practice_datadriventesting;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class Assignment_5 {

	public static void main(String[] args) throws SQLException {
	
			Driver driverRef = new Driver();
		DriverManager.registerDriver(driverRef);
		
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/test_db", "root", "root");
		
		Statement stat = conn.createStatement();
		
		ResultSet resultset = stat.executeQuery("select * from employees");
		
		while(resultset.next()) {
			System.out.println(resultset.getString(1)+"\t"+resultset.getString(2)+"\t"+resultset.getString(3)+"\t"+resultset.getString(4));
		}
		
	conn.close();
	} 

}
