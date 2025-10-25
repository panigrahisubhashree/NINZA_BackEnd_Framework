package com.comcast.crm.BaseTest;

import java.io.IOException;

import org.testng.annotations.BeforeSuite;

import com.comcast.crm.generic.Databaseutility.DatabaseUtility;
import com.comcast.crm.generic.Javautility.JavaUtility;
import com.comcast.crm.generic.fileutility.FileUtility;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class BaseAPIClass {

	public JavaUtility jlib = new JavaUtility();
	public FileUtility flib = new FileUtility();
	public DatabaseUtility dblib = new DatabaseUtility();
	public static RequestSpecification specReqobj;
	public static ResponseSpecification specResobj;
	
	@BeforeSuite
	public void ConfigBS() throws IOException {
		dblib.connectToDB();
		RequestSpecBuilder builder = new RequestSpecBuilder();
		builder.setContentType(ContentType.JSON);
		//builder.setAuth(basic("userName", "password"));
		//builder.addHeader(" ", " ");
		builder.setBaseUri(flib.getDataFromPropertiesFile("baseURI"));
		specReqobj = builder.build();
		
		ResponseSpecBuilder resBuilder = new ResponseSpecBuilder();
		resBuilder.expectContentType(ContentType.JSON);
		specResobj = resBuilder.build();
	}
}
