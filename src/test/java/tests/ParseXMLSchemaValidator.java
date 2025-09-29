package tests;

import static io.restassured.RestAssured.given;
import io.restassured.matcher.RestAssuredMatchers;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import org.testng.annotations.Test;

public class ParseXMLSchemaValidator {
	@Test
	public void valdiateXMLSchema()
	{
		given().
		when()
		.get("https://mocktarget.apigee.net/xml")
		.then()
		.assertThat().body(RestAssuredMatchers.matchesXsdInClasspath("api_get.xsd"));
	}

}
