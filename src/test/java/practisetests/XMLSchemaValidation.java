package practisetests;

import org.testng.annotations.Test;
import io.restassured.matcher.RestAssuredMatchers;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;

public class XMLSchemaValidation {
	@Test
	public void XMLResposneSehma()
	{
		given()
		.when()
		.get("https://restapi.adequateshop.com/api/Traveler?page=1")
		.then()
		.statusCode(200)
		.body(RestAssuredMatchers.matchesXsdInClasspath("api_get.xsd"));
		
	}

}
