package tests;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import static org.testng.Assert.ARRAY_MISMATCH_TEMPLATE;

import java.util.List;

import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.response.Response;

public class ParseXMLResponse {
	@Test(enabled=false)
	void testXMLResposne()
	{
		
	    //1. First Approach 
		/*given()
		.when()
		.get("https://mocktarget.apigee.net/xml").
		then()
		.statusCode(200)
		.body("root.firstName", equalTo("John"));*/
		
		//2.Second Approach
		Response res = given()
		.when()
		.get("https://mocktarget.apigee.net/xml");
		
		String FirstName = res.xmlPath().get("root.firstName").toString();
		String SecondName = res.xmlPath().get("root.lastName").toString();
		String State = res.xmlPath().get("root.state").toString();
		System.out.println("FirstName"+FirstName);
		System.out.println("SecondName"+SecondName);
		System.out.println("State"+State);
		Assert.assertEquals(FirstName,"John");
		Assert.assertEquals(SecondName,"Doe");
		Assert.assertEquals(State,"CA");
	}
	
	@Test
	void testXMLResposneBody()
	{
		Response res= given()
		.when()
		.get("https://mocktarget.apigee.net/xml");
		
		XmlPath xml=new XmlPath(res.asString());
		List<String> lst=xml.getList("root");
		System.out.println("Size"+lst.size());
	}
	
}
