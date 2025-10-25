package com.comcast.crm.generic.Databaseutility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.comcast.crm.generic.fileutility.FileUtility;
import com.mysql.cj.jdbc.Driver;
import com.mysql.cj.protocol.Resultset;

public class DatabaseUtility {
	static Connection conn = null;
	static ResultSet result = null;
	static FileUtility flib = new FileUtility();

	/*
	 * public void getConnection(String url, String username, String password) { try
	 * { Driver driver = new Driver(); DriverManager.registerDriver(driver); conn =
	 * DriverManager.getConnection(url,username,password); }catch(Exception e) {
	 * 
	 * } }
	 */
	public static void connectToDB() {
		Driver driverRef;
		try {
			driverRef = new Driver();
			DriverManager.registerDriver(driverRef);

			DriverManager.getConnection(flib.getDataFromPropertiesFile("DBurl"),
					flib.getDataFromPropertiesFile("DB_username"), flib.getDataFromPropertiesFile("DB_password"));
		} catch (Exception e) {
			e.printStackTrace();

		}
	}
	
	public boolean executeQueryVerifyAndGetData(String query, int columnIndex, String expectedData) throws SQLException {
		boolean flag = false;
		result= conn.createStatement().executeQuery(query);
		while(result.next()) {
			if(result.getString(columnIndex).equals(expectedData)){
				flag=true;
				break;
			}
		}
		if(flag) {
		
			System.out.println(expectedData +"data verified in database table");
		return true;	
		}else {
			System.out.println(expectedData +"data not verified in database table");
			return false;
		}
	
		
	}

	public void closeDbconnection() {
		try {
			conn.close();
		} catch (Exception e) {

		}

	}

	public ResultSet executeSelectQuery(String Query) {
		ResultSet result = null;
		try {
			Statement stat = conn.createStatement();
			result = stat.executeQuery(Query);
		} catch (Exception e) {

		}
		return result;
	}

	public int executeNonSelectQuery(String Query) {
		int result = 0;
		try {
			Statement stat = conn.createStatement();
			result = stat.executeUpdate(Query);

		} catch (Exception e) {

		}
		return result;

	}

}
