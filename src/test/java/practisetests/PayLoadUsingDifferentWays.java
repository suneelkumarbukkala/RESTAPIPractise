package practisetests;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

public class PayLoadUsingDifferentWays {
	
	//1.paylaod using HashMap
	@Test(priority=0)
	public void payLoadData()
	{
		HashMap data = new HashMap();
		data.put("name", "Scott");
		data.put("location", "Dallas");
		data.put("phone", "328736363");
		
		String courses[] = {"C","Python"};
		data.put("courses", courses);
		
		given()
		.contentType("application.json")
		.body(data)
		.when()
		.post("https://localhost:3000/students")
		.then()
		.statusCode(201)
		.body("name",equalTo("Scott"))
		.body("location",equalTo("Dallas"))
		.body("phone",equalTo("328736363"))
		.body("courses[0]",equalTo("C"))
		.body("courses[1]",equalTo("Python"))
		.log().all();	
	}
	
	//2.Payload using Json.org
	@Test(priority=1)
	public void payLoadDataJson()
	{
		JSONObject data = new JSONObject();
		data.put("name","Richord");
		data.put("location", "Kalist");
		data.put("phone", "8732633");
		
		String courses[]= {"Pyhton","C#"};
		data.put("courses", courses);
		
		given()
		.contentType("application.json")
		.body(data.toString())
		.when()
        .post("https://localhost:3000/students")
        .then()
        .statusCode(201)
        .body("name", equalTo("Richord"))
        .body("location", equalTo("Kalist"))
        .body("phone", equalTo("8732633"))
        .body("courses[0]",equalTo("Pyhton"))
        .body("courses[1]", equalTo("C#"))
        .log().all();
	}
	
	//3.Payload using POJO Class
	@Test(priority=2)
	public void payLoadUsingPojo()
	{
		Practise_Pojo pbj = new Practise_Pojo();
		
		pbj.setName("Munal");
		pbj.setLocation("Nampey");
		pbj.setPhone("32873276");
		String courses[] = {"Java","Ruby"};
		pbj.setCourses(courses);
		
		given()
		.contentType("application.json")
		.body(pbj)
		.when()
		.post("https://localhost:3000/students")
		.then()
		.statusCode(201)
		.log().all();	
	}
	
	@Test()
	public void payLoadUsingExternalJson() throws FileNotFoundException
	{
		File file = new File(".//testdata//data.json");
		FileReader fileReader = new FileReader(file);
		JSONTokener token = new JSONTokener(fileReader);
		
		JSONObject data = new JSONObject(token);
		
		given()
		.contentType("application.json")
		.body(data.toString())
		.then()
		.statusCode(201)
		.log().all();
		
	}

	
}
