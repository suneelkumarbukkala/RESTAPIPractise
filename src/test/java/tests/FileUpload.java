package tests;

import java.io.File;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;

public class FileUpload {
@Test
public void fileUploadTest()
{
	File fname=new File("C:\\Users\\suneel.b\\Git Hub Credentials.txt");
	
	given()
	.multiPart("file1",fname)
	.multiPart("file2",fname)
	.contentType("multi-part/json")
	.when()
	.post("http://localhost:8080/uploadFile")
	.then()
	.statusCode(200).log().all();
}
}
