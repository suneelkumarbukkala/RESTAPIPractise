package tests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class AuthenticationsVerify {
	//@Test(priority=0)
	public void basicAuthentication()
	{
		given()
		.auth().basic("postman","password")
		.when()
		.get("https://postman-echo.com/basic-auth")
		.then()
		.statusCode(200)
		.body("authenticated", equalTo(true));
	}
	
	//@Test(priority=1)
	public void digestAuthtication()
	{
		given()
		.auth().digest("postman","password")
		.when()
		.get("https://postman-echo.com/basic-auth")
		.then()
		.statusCode(200)
		.body("authenticated", equalTo(true));
	}
   
	//@Test(priority=2)
	public void prremtiveAuthentication()
	{
		given()
		.auth().preemptive().basic("postman","password")
		.when()
		.get("https://postman-echo.com/basic-auth")
		.then()
		.statusCode(200)
		.body("authenticated", equalTo(true));
	}
	
	@Test(priority=3)
	public void bearerToken()
	{
		String bearerToken = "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";
		
		given()
		.headers("Authorization","Bearer "+bearerToken)
		.when()
		.get("https://api.github.com/user/repos")
		.then()
		.statusCode(200)
		.log().all();	
	}
}
