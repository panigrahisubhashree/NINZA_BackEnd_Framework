package com.comcast.crm.generic.JsonUtility;
import static io.restassured.RestAssured.*;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import com.comcast.crm.generic.fileutility.FileUtility;
import com.jayway.jsonpath.JsonPath;

import io.restassured.response.Response;

public class JsonUtility {

	FileUtility flib = new FileUtility();
	public String  getDataFromJSONFile(String key) throws IOException, ParseException {
		
		FileReader fileR = new FileReader("./ConfigAppData/commondata.properties");
		
		
		JSONParser parser = new JSONParser();
		Object obj = parser.parse(fileR);
		JSONObject map = (JSONObject)obj;
		String data=(String)map .get(key);
		return data;
	
	}
	
	public String getDataFromJsonPath(Response resp, String jsonxpath) {
		
		List<Object> list = JsonPath.read(resp.asString(), jsonxpath);
		return list.get(0).toString();
		
	}
	
	public String getDataOnXpath(Response resp, String xmlpath) {
		
		return resp.xmlPath().getString(xmlpath);
		
	}
	
	public boolean verifyDataOnJsonPath(Response resp, String jsonxpath, String expectedData) {
		
		List<String> list = JsonPath.read(resp.asString(), jsonxpath);
		boolean flag= false;
		for(String str :list) {
			if(str.equals(expectedData)) {
				System.out.println(expectedData +"is available==PASS");
				flag=true;
			}
		}
		if(flag==false) {
			System.out.println(expectedData +"is not available==FAIL");
		}
		
		return flag;
		
	}
	public String getAccessToken() throws IOException {
		Response resp= given()
				.formParam("client_id", flib.getDataFromPropertiesFile("client_ID"))
				.formParam("client_secret", flib.getDataFromPropertiesFile("client_secret"))
				.formParam("grant_type", flib.getDataFromPropertiesFile("client_Credentails"))
				.when()
				.post("http://49.249.28.218:8180/auth/realms/ninza/protocol/openid-connect/token");
		resp.then()
		.log().all();
		String token = resp.jsonPath().get("access_token");
		return token;
		
	}
	
	/* Auth url- http://49.249.28.218:8180/auth/realms/ninza/protocol/openid-connect/token
	client-id: ninza-client
	client secret: gPQBf1Yxew5OMccMhzos1GefIyiSnXzM   */
	
	
	
	
	
	
}
