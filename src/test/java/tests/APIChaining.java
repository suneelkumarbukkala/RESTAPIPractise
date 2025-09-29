package tests;
import org.testng.annotations.Test;
import com.github.cliftonlabs.json_simple.JsonObject;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONObject;

public class APIChaining {
	@Test(priority=0)
	public void createUser()
	{
		String BearerToken = "21198277de4dafb7be352c8b733a2389091b3ba7cf0ce3463cc93435976f8a5c";
		
		Faker faker = new Faker();
		
		JsonObject jsonData=new JsonObject();
		
		jsonData.put("name",faker.name().fullName().trim());
		jsonData.put("email", faker.internet().emailAddress());
		jsonData.put("gendar", "male");
		jsonData.put("status", "inactive");
		
	    given()
	    .header("Authroziation","Bearer "+BearerToken)
	    .contentType("application/json")
	    .body(jsonData.toString())
		.when()
		.post("https://gorest.co.in/public/v2/users")
		.then()
		.log().all();	
	}
	
	@Test(enabled=false)
	public void getUser()
	{
		String BearerToken = "21198277de4dafb7be352c8b733a2389091b3ba7cf0ce3463cc93435976f8a5c";
		
		given()
		.header("Authroziation","Bearer "+BearerToken)
		.contentType("application/json")
		.when()
		.get("https://gorest.co.in/public/v2/users/8074152")
		.then()
		.statusCode(200)
		.log().all();
	}
}
