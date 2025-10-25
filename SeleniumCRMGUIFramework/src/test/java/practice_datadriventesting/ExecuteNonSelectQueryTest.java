package practice_datadriventesting;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class ExecuteNonSelectQueryTest {

	public static void main(String[] args) throws SQLException {
	
		Driver driverRef = new Driver();
		DriverManager.registerDriver(driverRef);
		Connection conn = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninza_hrm", "root", "root");
		
		Statement stat = conn.createStatement();
		
		int result = stat.executeUpdate("insert into project values('11','MS DHONI','21/05/25','BANGALORE','created','10')");
		
		System.out.println(result);

	}

}
