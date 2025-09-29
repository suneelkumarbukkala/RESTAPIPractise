package practisetests;

import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import com.github.javafaker.Faker;
import io.restassured.response.Response;

public class APIChaining {
	
	Faker faker = null;
	@Test
	public void createUser(ITestContext context)
	{
		String BearerToken = "21198277de4dafb7be352c8b733a2389091b3ba7cf0ce3463cc93435976f8a5c";
		
	    faker = new Faker();
		
		JSONObject json = new JSONObject();
		json.put("name", faker.name().name());
		json.put("email", faker.internet().emailAddress());
		json.put("gendar", "Male");
		json.put("status","inactive");
		
		int id = given()
		.header("Authorization","bearer "+BearerToken)
		.contentType("application/json")
		.body(json.toString())
		.when()
		.post("https://gorest.co.in/public/v2/users")
	    .jsonPath().get("id");
		
		System.out.println("id="+id);
		context.setAttribute("Id", id);
		
	}
	
	@Test
	public void getUserDetails(ITestContext context)
	{
		
		String BearerToken = "21198277de4dafb7be352c8b733a2389091b3ba7cf0ce3463cc93435976f8a5c";
		
		given()
		.header("Authorization","bearer "+BearerToken)
		.pathParam("Id",context.getAttribute("Id"))
		.when()
		.get("https://gorest.co.in/public/v2/users/{Id}")
		.then()
		.statusCode(200)
		.log().all();	
	}
	
	@Test
	public void updateUser(ITestContext context)
	{
		String BearerToken = "21198277de4dafb7be352c8b733a2389091b3ba7cf0ce3463cc93435976f8a5c";
		
		JSONObject jsonData  = new JSONObject();
		
		jsonData.put("name", faker.name().name());
		jsonData.put("email",faker.internet().emailAddress());
		jsonData.put("gendar","Male");
		jsonData.put("status","active");
		
		given()
		.header("Authorization","bearer "+BearerToken)
		.pathParam("Id",context.getAttribute("Id"))
		.body(jsonData.toString())
		.when()
		.put("https://gorest.co.in/public/v2/users/{Id}")
		.then()
		.statusCode(200)
		.log().all();
		
	}
	
	@Test
	public void deleteUser(ITestContext context)
	{
		String BearerToken = "21198277de4dafb7be352c8b733a2389091b3ba7cf0ce3463cc93435976f8a5c";
		
		given()
		.header("Authorization","bearer "+BearerToken)
		.pathParam("Id",context.getAttribute("Id"))
		.when()
		.delete("https://gorest.co.in/public/v2/users/{Id}")
		.then()
		.statusCode(404)
		.log().all();
	}

}
