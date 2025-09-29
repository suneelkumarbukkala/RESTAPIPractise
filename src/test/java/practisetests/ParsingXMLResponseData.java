package practisetests;


import org.testng.annotations.Test;
import io.restassured.response.Response;
import io.restassured.path.xml.XmlPath;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import static org.testng.Assert.ARRAY_MISMATCH_TEMPLATE;

import java.util.List;

import org.testng.Assert;

public class ParsingXMLResponseData {
	@Test(priority=0)
	public void parseXMLResponse()
	{
		given().
		when()
		.get("https://restapi.adequateshop.com/api/Traveler?page=1")
		.then()
		.statusCode(200)
		.header("Content-Type","application/xml")
		.body("TravellerInformationResponse.travelers.Travelinfromation[1].name",equalTo("Vijay Bharath"));
	}
	
	@Test(priority=1)
	public void parseXMLReposneData()
	{
		Response res  = given()
		.when()
		.get("https://restapi.adequateshop.com/api/Traveler?page=1");
		
		Assert.assertEquals(res.getStatusCode(), 200);
		Assert.assertEquals(res.xmlPath().get("TravelerinformationResposne.traveler.TravelerInformation[0].name"), "Vijay Bharath");
	}
	
	@Test(priority=2)
	public void parseXMLResposneData()
	{
		Response res = given()
		.when()
		.get("https://restapi.adequateshop.com/api/Traveler?page=1");
		
		XmlPath xml=new XmlPath(res.asString());
		
		List<String> traveller = xml.getList("TravelerInformationResponse.traveler.TravelInformation.name");
		
		System.out.println("Size"+traveller.size());
		
		for(int i=0;i<traveller.size();i++)
		{
			System.out.println("Name\t"+traveller.get(i).trim());
		}
		
	}
}
