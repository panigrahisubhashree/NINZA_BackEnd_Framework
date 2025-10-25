package practice_datadriventesting;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SampleTest {

	public static void main(String[] args) throws SQLException {
	
		//step1- load/register the database driver
		com.mysql.cj.jdbc.Driver driverRef =  new com.mysql.cj.jdbc.Driver();
		DriverManager.registerDriver(driverRef);
		
		//step2- connect to database
		Connection conn = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninza_hrm", "root", "root");
		
		//step3- create sql statement
		Statement stat = conn.createStatement();
		
		//step4- execute select query and get result
		ResultSet resultset = stat.executeQuery("select * from project");
		
		while(resultset.next()) {
			System.out.println(resultset.getString(1)+"\t"+resultset.getString(2)+"\t"+resultset.getString(3)+"\t"+resultset.getString(4)+"\t"+resultset.getString(5));
			
		}
		conn.close();
		
	}

}
