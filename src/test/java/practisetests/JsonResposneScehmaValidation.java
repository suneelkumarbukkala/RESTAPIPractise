package practisetests;

import org.testng.annotations.Test;
import io.restassured.module.jsv.JsonSchemaValidator;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;

public class JsonResposneScehmaValidation {
	@Test
	public void jsonSchema()
	{
		given()
		.contentType("application/json")
		.when()
		.get("http://localhost:3000/store")
		.then()
		.assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath("get_users_response_schema.json"));
	}

}
