package practisetests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matcher.*;
import org.json.*;
import com.google.gson.JsonObject;
import io.restassured.response.Response;

public class PasringJsonResponse {
	@Test(enabled=false)
	public void  parseJsonResponse()
	{
		given()
		.contentType("ContentType.JSON")
		.when()
		.get("http://localhost:3000/batters")
		.then()
		.body("batter[2].title", equalTo("Blueberry"))
		.log().all();
	}
	
	@Test(priority=1)
	public void parseJsonObject()
	{
		Response res  = given()
		.contentType("application/json")
		.when()
		.get("http://localhost:3000/batters");
		
		JSONObject json=new JSONObject(res.asString());
		
		for(int i=0;i<json.getJSONArray("batter").length();i++)
		{
			String Title = json.getJSONArray("batter").getJSONObject(i).get("type").toString();
			System.out.println("Type\t"+Title);
		}
	}
}
