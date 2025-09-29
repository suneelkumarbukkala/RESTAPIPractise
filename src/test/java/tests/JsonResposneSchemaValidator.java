package tests;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import java.util.HashMap;
import org.testng.annotations.Test;
import io.restassured.module.jsv.JsonSchemaValidator;

public class JsonResposneSchemaValidator {
	@Test
	public void validateUserSchema()
	{
        /*given()
		.when()
		.get("https://reqres.in/api/users?page=1")
		.then().log().all();
		//.assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath("get_users_response_schema.json"));*/
        
        given()
		.pathParam("mypath","users")
		.queryParam("page",2).
		when()
		.get("https://reqres.in/api/{mypath}").
		
		then()
		.assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath("get_users_response_schema.json"));
		
	}

}
