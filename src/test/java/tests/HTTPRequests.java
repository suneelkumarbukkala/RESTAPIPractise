package tests;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import java.util.HashMap;
import org.testng.annotations.Test;
public class HTTPRequests {

	@Test(priority=0)
	void getUsers()
	{
		given()
		
		.when()
		.get("https://reqres.in/api/users?page=2")
		
		.then()
		.statusCode(200)
		.body("page",equalTo(2))
		.log().all();
		System.out.println("---------------------------------------------------------");
	}
	
	//@Test(priority=1)
	void createUser()
	{
		HashMap payload=new HashMap();
		payload.put("name","lotus");
		payload.put("job", "post");
		
		given()
		.contentType("application/json")
		.body(payload).urlEncodingEnabled(true)
		
		.when()
		.post("https://reqres.in/api/users")
		
		.then()
		//.statusCode(401)
	    //.body("job",equalTo("post"))
	    .log().all();
	}
	
	//@Test(priority=2)
	void updateUser()
	{
		HashMap data=new HashMap();
		data.put("name","Kath");
		data.put("job","network");
		
		given()
		.contentType("application/json")
		.body(data)
		
		.when()
		.put("https://reqres.in/api/users/2")
		
		.then()
		.statusCode(200)
		.log().all();
	}
	
	//@Test(priority=3)
	public void deleteUser()
	{
		given()
		.
		when()
		.delete("https://reqres.in/api/users/2")
		.then()
		.statusCode(204);
	}
}
