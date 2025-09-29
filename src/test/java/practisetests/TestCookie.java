package practisetests;

import org.testng.annotations.Test;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.HashMap;
import java.util.Map;

public class TestCookie {
	
	@Test(enabled=false)
	public void cookie()
	{
		given()
		.when()
		.get("https://www.google.com/")
		.then().log().all();		
	}
	
	@Test
	public void getCookiesData()
	{
		Response res  = given()
		.when()
		.get("https://www.google.com/");
		
		//1.Get one coockie value
		String cookie= res.getCookie("AEC");
		System.out.println("AEC\t"+cookie);
		
		//2.Get All cookies Value
		 Map<String,String> map = res.getCookies();
		 
		 for(Map.Entry<String,String> data:map.entrySet())
		 {
			 String key =  data.getKey();
			 String value  = data.getValue();
			 System.out.println(key+"---->"+value);
		 }
		
	}

}
