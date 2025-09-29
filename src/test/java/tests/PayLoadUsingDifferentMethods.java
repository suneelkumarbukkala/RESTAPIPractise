package tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

public class PayLoadUsingDifferentMethods {
	
	//1.Payload using HashMap
	@Test(enabled=false)
	void payloadUsingHashMap() throws Exception
	{
		//RestAssured.registerParser("text/plain", Parser.JSON);
		HashMap data=new HashMap<String,Object>();
		data.put("name","Maxmull");
		data.put("location","China");
		data.put("phone","9832763276");
		String courses[]= {"C#","Python"};
		data.put("courses", courses);
		
	
		given().
		contentType("application/json")
		.body(data).
		urlEncodingEnabled(true).
		
		when()
		.post("http://localhost:3000/Students")
		
		.then()
		.statusCode(404)
		.body("name", equalTo("Maxmull"))
		.body("location", equalTo("China"))
		.body("courses[0]",equalTo("C#"))
		.body("courses[1]",equalTo("Python"))
		//.header("Content-type","application/json; charset=utf-8")
		.log().all();
		}
	
	//2.Payload using JsonObject
	@Test(priority=0)
	void payLoadUsingJson() throws Exception
	{
		//RestAssured.registerParser("text/plain", Parser.JSON);
		String courses[]= {"C++","Ruby"};
		JSONObject data=new JSONObject();
		data.put("name","Karmin");
		data.put("location","HongKong");
		data.put("phone","83276633");
		data.put("courses",courses);
		
	
		given()
		.contentType("application/json")
		.body(data.toString()).
		urlEncodingEnabled(true).
		
		when()
		.post("http://localhost:3000/Students").
		
		
		then()
		//.statusCode(404)
		.body("name", equalTo("Karmin"))
		.body("location", equalTo("HongKong"))
		.body("courses[0]",equalTo("C++"))
		.body("courses[1]",equalTo("Ruby"))
		.header("content-Type","text/plain; charset=UTF-8")
		.log().all();
	}
	
	//3.Payload using POJO Classes
	@Test(enabled=false)
	void  payloadUsingPojoClasses()
	{
		Pojo_PostRequest data=new Pojo_PostRequest();
		data.setName("MarkMullen");
		data.setLocation("Dallas");
		data.setPhone("983276");
		String courses[]= {"PHP","Angular"};
		data.setCourses(courses);
		
		given()
		.accept("application/json").
		body(data).
		
		when().
		post("http://localhost:3000/Students").
		
		then()
		.body("name", equalTo("MarkMullen"))
		.body("location", equalTo("Dallas"))
		.body("courses[0]",equalTo("PHP+"))
		.body("courses[1]",equalTo("Angular"))
		.header("content-Type","text/plain; charset=UTF-8")
		.log().all();
		}
     
	@Test(enabled=false)
	void payloadUsingJsonFile() throws Exception
	{
		File fl=new File(".\\testdata\\data.json");
		FileReader fs=new FileReader(fl);
		JSONTokener jt=new JSONTokener(fs);
		JSONObject data=new JSONObject(jt);
		
		given()
		.contentType("application/json")
		.body(data.toString()).
		urlEncodingEnabled(true).
		
		when()
		.post("http://localhost:3000/Students").
		
		then()
		//.statusCode(404)
		.body("name", equalTo("Karmin"))
		.body("location", equalTo("HongKong"))
		.body("courses[0]",equalTo("C++"))
		.body("courses[1]",equalTo("Ruby"))
		.header("content-Type","text/plain; charset=UTF-8")
		.log().all();
	}
}
