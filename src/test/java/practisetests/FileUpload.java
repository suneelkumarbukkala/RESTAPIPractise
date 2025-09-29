package practisetests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import java.io.File;

public class FileUpload {
	@Test
	public void singleFile()
	{
		File file = new File("C:\\Users\\suneel.b\\Jenkins");
		
		given()
		.multiPart("file",file)
		.contentType("multipart/form-data")
		.when()
		.post("http://localhost:8080/uploadFile")
		.then()
		.statusCode(200)
		.body("fileName",equalTo("Jenkins"))
		.log().all();		
	}
	
	@Test
	public void multipleFilesUpload()
	{
		File file1 =  new File("C:\\Users\\suneel.b\\Jenkins");
		File file2 =  new File("C:\\Users\\suneel.b\\Git Hub Credentials.txt");
		
		given()
		.multiPart("file","file1")
		.multiPart("file","file2")
		.contentType("multipart/form-data")
		.when()
		.post("http://localhost:8080/uploadFile")
		.then()
		.statusCode(200)
		.body("[0].fileName",equalTo("Jenkins"))
		.body("[1].fileName",equalTo("Git Hub Credentials.txt"))
		.log().all();
	}
}
