package tests;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import java.util.HashMap;
import java.util.Map;
import org.testng.annotations.Test;
import io.restassured.response.Response;

public class Test_Cookies {
	@Test(priority=0)
	void testCookies()
	{
		given().
		
		when()
		.get("https://www.google.com/").
		
		then()
		.statusCode(200)
		.log().all();
	}
	
	@Test(priority=1)
	void getCookiesInfo()
	{
		Response Response = given()
		.when()
		.get("https://www.google.com/");
		
		//get single cookie value
		System.out.println(Response.getCookie("AEC"));
		
		//getting all cookie values
		Map<String,String> cookies=Response.getCookies();
		
		for(Map.Entry<String,String> dep:cookies.entrySet())
		{
			String Key = dep.getKey();
			String value = dep.getValue();
			System.out.println(Key+":------>"+value);
		}
	}
}
