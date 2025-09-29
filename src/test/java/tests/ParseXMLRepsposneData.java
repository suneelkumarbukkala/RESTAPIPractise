package tests;

import org.testng.annotations.Test;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import static org.testng.Assert.ARRAY_MISMATCH_TEMPLATE;

import java.util.List;

import org.testng.Assert;

public class ParseXMLRepsposneData {
	@Test(enabled=false)
	public void parseXMLDataApproachOne()
	{
		given().
		when()
		.get("https://restapi.adequateshop.com/api/Traveler?page=1")
		.then()
		.statusCode(200)
		.header("content-Type","application/xml; charSet-utf-8")
		.body("TravelInformationResposne.travelers.Travelinformation.name",equalTo("Vijay Bharath Reddy"));
	}
	@Test(enabled=false)
	public void parseXMLDataApproachSecond()
	{
		Response res = given().
		when()
		.get("https://restapi.adequateshop.com/api/Traveler?page=1");
		
		Assert.assertEquals(res.statusCode(),200);
		String Name = res.xmlPath().get("TravelInformationResposne.travelers.Travelinformation.name").toString();
		Assert.assertEquals(Name.trim(),"Vijay Bharath Reddy");

    }
	
	@Test
	public void parseXMLDataApproachThird()
	{
		Response res = given()
		.when()
		.get("https://restapi.adequateshop.com/api/Traveler?page=1");
		
		XmlPath xml = new XmlPath(res.asString());
		List<String> travelers = xml.getList("TravelInformationResposne.travelers.Travelinformation");
		Assert.assertEquals(travelers.size(),10);
		List<String> travelsInfo = xml.getList("TravelInformationResposne.travelers.Travelinformation.name");
		boolean status=false;
		for(String travelData:travelsInfo)
		{
			 if(travelData.equals("Vijay Bharath Reddy"))
			 {
				 status = true;
				 break;
			 }
		}
		Assert.assertEquals(status, true);
	}
}	
