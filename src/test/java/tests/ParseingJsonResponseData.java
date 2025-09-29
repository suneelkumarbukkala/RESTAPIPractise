package tests;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.json.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.google.gson.JsonObject;
import io.restassured.response.Response;

public class ParseingJsonResponseData {
	@Test(enabled=false)
	void testJsonResponse()
	{
		Response resposne  = given().
		when().
		get("http://localhost:3000/title");
		
		String Title=resposne.jsonPath().get("[3].title").toString();
		System.out.println(Title);
		Assert.assertEquals(Title,"Speaking JavaScript");
	}
	
	@Test(priority=1)
	void getAllBookTitles()
	{
		Response resposne  = given().
				when().
				get("http://localhost:3000/batters");
	 JSONObject json=new JSONObject(resposne.asString());	
	 System.out.println("Length="+json.getJSONArray("batter").length());
	 for(int i=0;i<json.getJSONArray("batter").length();i++)
	 {
		 String Type = json.getJSONArray("batter").getJSONObject(i).get("type").toString();
		 String id=json.getJSONArray("batter").getJSONObject(i).get("id").toString();
		 //System.out.println("id:\t"+id);
		 //System.out.println("Type:\t"+Type);
		 if(Type.equalsIgnoreCase("Devil's Food"))
		 {
			 System.out.println("Record Matched");
			 System.out.println("id:\t"+id);
			 System.out.println("Type:\t"+Type);
			 break;
		 }
	 }

   }
	
  //@Test(priority=2)
  void testBattersResponse()
		{
			given().
			when().
			get("http://localhost:3000/batters").
			then().
			statusCode(200)
			.body("batter[2].id",equalTo("1003"))
			.body("batter[2].type", equalTo("Blueberry"));
		}
  
  @Test(priority=3)
  public void getBatters()
  {
	 Response res= given()
	 .when()
	 .get("http://localhost:3000/batters");
	 
	 JSONObject json=new JSONObject(res.asString());
	 for(int i=0;i<json.getJSONArray("batter").length();i++)
	 {
		 String Type = json.getJSONArray("batter").getJSONObject(i).get("type").toString();
		 System.out.println("Type:\t"+Type);
	 } 
  }
}
