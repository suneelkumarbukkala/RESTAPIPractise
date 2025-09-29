package practisetests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class Authntications {
	//@Test(priority=0)
	public void basicAuth()
	{
	   given()
	   .auth().basic("postman","password")
	   .when()
	   .get("https://postman-echo.com/basic-auth")
	   .then()
	   .statusCode(200)
	   .body("authenticated", equalTo(true))
	   .log().all();   
	}
	
	//@Test(priority=1)
	public void digestAuth()
	{
		given()
		.auth().digest("postman","password")
		.when()
		.get("https://postman-echo.com/basic-auth")
		.then()
		.statusCode(200)
		.body("authenticated",equalTo(true))
		.log().all();
	}
	
	//@Test(priority=2)
	public void preemptiveAuth()
	{
		given()
		.auth().preemptive().basic("postman","password")
		.when()
		.get("https://postman-echo.com/basic-auth")
		.then()
		.statusCode(200)
		.body("authenticated", equalTo(true))
		.log().all();
	}
	
	@Test(priority=3)
	public void bearerAuth()
	{
		String bearerToken = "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";
		
		given()
		.header("Authorization","Bearer "+bearerToken)
		.when()
		.get("https://api.github.com/user/repos")
		.then()
		.statusCode(200)
		.log().all();	
	}

}
