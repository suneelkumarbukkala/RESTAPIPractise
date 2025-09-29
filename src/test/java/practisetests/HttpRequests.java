package practisetests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import java.util.HashMap;

public class HttpRequests {
	
	int id;
	
	@Test(priority=0)
	public void getUser()
	{
		given()
		
		.when()
		.get("https://reqres.in//api/users?page=2")
		
		.then()
		.statusCode(200)
		.body("page",equalTo(2))
		.log().all();
		System.out.println("Get USer API Exeucted");
	}
	
	@Test(priority=1)
	public void createUser()
	{
		HashMap data = new HashMap();
		
		data.put("name","morpheus");
		data.put("job", "leader");
		
		id = given()
		.contentType("application.json")
		.body(data)
		.when()
		.post("https://reqres.in/api/users")
		.jsonPath().getInt("id");
		
		System.out.println("Create User API exeucted");
	}
	
	@Test(priority=2,dependsOnMethods={"createUser"})
	public void updateUser()
	{
		HashMap data = new HashMap();
		data.put("name","morpheus");
		data.put("job", "zion resident");
		
		given()
		.contentType("application.json")
		.body(data)
		
		.when()
		.put("https://reqres.in/api/users/2")
		.then()
		.statusCode(200)
		.body("job", equalTo("zion resident"))
		.log().all();
		
		System.out.println("Update User API exuetced");
	}
	
	@Test
	public void deleteUser()
	{
		given()
		.when()
		.delete("https://reqres.in/api/users/"+id)
		.then()
		.statusCode(204)
		.log().all();
		System.out.println("Delete User API Executed");
		
	}

}