package practisetests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class QueryAndPathParams {
	@Test
	public void queryAndPathParams()
	{
		//https://reqres.in/api/users?page=1&&id=2
		
		given()
		.pathParam("mypath","users")
		.queryParam("page",1)
		.queryParam("id",2)
		.when()
		.get("https://reqres.in/api/{mypath}")
		.then()
		.statusCode(200)
		.log().all();
	}

}
