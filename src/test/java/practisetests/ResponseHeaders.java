package practisetests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import org.testng.annotations.Test;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class ResponseHeaders {
	
	@Test(enabled=false)
	public void verifyHeader()
	{
		given()
		.when()
		.get("https://www.google.com/")
		.then()
		.header("Content-Type","text/html; charset=ISO-8859-1")
		.header("Content-Encoding", "gzip")
		.header("server","gws")
		.log().all();
	}
	
	@Test
	public void getHeaders()
	{
		Response res = given()
		.when()
		.get("https://www.google.com/");
		
		//1.get Header
		String header  = res.getHeader("Content-Type");
		System.out.println("header_value\t"+header);
		
		//2.Get all headers
		Headers headers=res.getHeaders();
		for(Header head:headers)
		{
			System.out.println(head.getName()+"\t"+head.getValue());
		}
	}
}
