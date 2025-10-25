package com.ninza.hrm.api.employeeTest;

import static io.restassured.RestAssured.*;

import java.io.IOException;
import java.sql.SQLException;
import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.comcast.crm.BaseTest.BaseAPIClass;
import com.comcast.crm.generic.Databaseutility.DatabaseUtility;
import com.comcast.crm.generic.ExcelUtility.ExcelUtility;
import com.comcast.crm.generic.Javautility.JavaUtility;
import com.comcast.crm.generic.JsonUtility.JsonUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.ninza.hrm.constants.endpoints.IEndpoint;

import io.restassured.http.ContentType;

public class EmployeeTest extends BaseAPIClass {

	ExcelUtility elib = new ExcelUtility();
	FileUtility flib = new FileUtility();
	JavaUtility jlib = new JavaUtility();
	DatabaseUtility dlib = new DatabaseUtility();
	JsonUtility jslib = new JsonUtility();
	ProjectPojo pobj;
	String projectName;
	
	@Test
	public void addEmployeeTest() throws SQLException, IOException {
		// create random number
		String BASEURI = flib.getDataFromPropertiesFile(baseURI);

		String projectName = "ABB_" + jlib.getRandomNumber();
		String userName = "user" + jlib.getRandomNumber();

		ProjectPojo pobj = new ProjectPojo(projectName, "Created", "subhashree", 0);

		given().contentType(ContentType.JSON).body(pobj).when().post(BASEURI+IEndpoint.Add_PROJ).then()
				.log().all();

		// api-2==> add employee to same project

		EmployeePojo empojo = new EmployeePojo("Architect", "07/12/1996", "abc@gmail.com", userName, 5, "9874561230",
				projectName, "ROLE_ADMIN", userName);

		given()
		.contentType(ContentType.JSON).body(empojo)
		.when()
		.post(BASEURI+"/employees")
		.then()
		.assertThat().contentType(ContentType.JSON)
		.assertThat().statusCode(201)
		.and()
		.time(Matchers.lessThan(3000l))
		.log().all();
	

		boolean flag = dlib.executeQueryVerifyAndGetData("select * from employee", 5, userName);
		Assert.assertTrue(flag, "Employee name in DB in not verified");
		dlib.closeDbconnection();
		// verify the projectname in db layer
		/*boolean flag = false;
		Driver driver = new Driver();
		DriverManager.registerDriver(driver);
		Connection conn = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninza_hrm", "root@%", "root");

		ResultSet result = conn.createStatement().executeQuery("select*from employee");

		while (result.next()) {
			if (result.getString(5).equals(userName)) {
				flag = true;
				break;
			}
			conn.close();
			Assert.assertTrue(flag,"employee name in db is not verified");
		}*/

	}
	@Test
	public void addEmployeeWithoutEmailTest() throws IOException {
		
		//create an object to pojo class
		String BASEURI = flib.getDataFromPropertiesFile(baseURI);

		String projectName = "ABB_" + jlib.getRandomNumber();
		String userName = "user" + jlib.getRandomNumber();
		
		
		ProjectPojo pobj = new ProjectPojo(projectName, "Created", "subhashree", 0);

		given().contentType(ContentType.JSON).body(pobj).when().post(BASEURI+IEndpoint.Add_PROJ)
		.then()
		.log().all();
		
		//api-2==> add employee to same project
		
		EmployeePojo empojo = new EmployeePojo("Architect", "07/12/1996", " ", userName, 5, "9874561230",
				projectName, "ROLE_ADMIN", userName);

		given()
		.contentType(ContentType.JSON).body(empojo)
		.when()
		.post(BASEURI+IEndpoint.Add_Emp)
		.then()
		.assertThat().contentType(ContentType.JSON)
		.assertThat().statusCode(500)
		.log().all();
		
		
		
		
	}


}
