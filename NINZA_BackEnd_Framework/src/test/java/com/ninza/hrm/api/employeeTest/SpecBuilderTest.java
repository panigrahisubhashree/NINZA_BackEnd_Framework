package com.ninza.hrm.api.employeeTest;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class SpecBuilderTest {

	public RequestSpecification spec;
	public ResponseSpecification specRes;
	@Test
	public void sampleTest() {
		RequestSpecBuilder requestspec = new RequestSpecBuilder()
				.setBaseUri("http://49.249.28.218:8091")
				.setAuth(RestAssured.basic("userName", "password"))
				.addHeader("param1", "value1")
				.setContentType(ContentType.JSON);
		
		spec= requestspec.build();
		given()
		.spec(spec)
		.when()
		.get("/projects")
		.then()
		.log().all();
		
		ResponseSpecBuilder responsespec = new ResponseSpecBuilder()
				.expectContentType(ContentType.JSON);
		specRes=responsespec.build();
		given()
		.spec(spec)
		.when()
		.get("/projects")
		.then()
		.spec(specRes)
		.log().all();
	
	
	}
}
