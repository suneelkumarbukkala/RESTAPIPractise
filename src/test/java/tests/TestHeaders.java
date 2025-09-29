package tests;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class TestHeaders {
	
	@Test(enabled=false)
	void test_Header()
	{
		given().
		when().
		get("https://www.google.com/").
		then()
		.header("Content-Type", "text/html; charset=ISO-8859-1")
		.and()
		.header("content-encoding","gzip")
		.and()
		.header("server","gws");
	}
	
	@Test(priority=1)
	void getAllHeaders()
	{
		Response response = given().
		when()
		.get("https://www.google.com/");
		
		Headers headers = response.getHeaders();
		for(Header data:headers)
		{
			String key=data.getName();
			String value=data.getValue();
			System.out.println(key+":\t"+value);
		}
		
		
	}

}
