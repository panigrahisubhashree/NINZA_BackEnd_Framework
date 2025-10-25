package com.ninza.hrm.api.employeeTest;

import static io.restassured.RestAssured.*;

import java.io.IOException;
import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Random;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.comcast.crm.BaseTest.BaseAPIClass;
import com.comcast.crm.generic.Databaseutility.DatabaseUtility;
import com.comcast.crm.generic.ExcelUtility.ExcelUtility;
import com.comcast.crm.generic.Javautility.JavaUtility;
import com.comcast.crm.generic.JsonUtility.JsonUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.mysql.cj.jdbc.Driver;
import com.ninza.hrm.constants.endpoints.IEndpoint;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class ProjectTest extends BaseAPIClass {
	ExcelUtility elib = new ExcelUtility();
	FileUtility flib = new FileUtility();
	JavaUtility jlib = new JavaUtility();
	DatabaseUtility dlib = new DatabaseUtility();
	JsonUtility jslib = new JsonUtility();
	ProjectPojo pobj;
	String projectName;
	String BASEURI;

	@Test
	public void addSingleProjectWithCreatedTest() throws SQLException, IOException {
		BASEURI = flib.getDataFromPropertiesFile(baseURI);

		String ExpectedSuccessMsg = "Successfully Added";
		String projectName = "ABB_" + jlib.getRandomNumber();

		ProjectPojo pobj = new ProjectPojo(projectName, "Created", "subhashree", 0);

		Response resp = given().contentType(ContentType.JSON).body(pobj).when().post(BASEURI + IEndpoint.Add_PROJ);

		resp.then().assertThat().statusCode(201).assertThat().time(Matchers.lessThan(3000l)).assertThat()
				.contentType(ContentType.JSON).log().all();

		String actualMsg = resp.jsonPath().get("msg");
		Assert.assertEquals(ExpectedSuccessMsg, actualMsg);

		// verify the projectname in db layer
		boolean flag = dlib.executeQueryVerifyAndGetData("select * from project", 4, projectName);
		Assert.assertTrue(flag, "project in DB in not verified");
		dlib.closeDbconnection();
	}
		

	@Test(dependsOnMethods = "addSingleProjectWithCreatedTest")
	public void createDuplicateprojectTest() {
		given().contentType(ContentType.JSON).body(pobj).when().post(BASEURI+IEndpoint.Add_PROJ).then()
				.assertThat().statusCode(409).log().all();
	}
}
