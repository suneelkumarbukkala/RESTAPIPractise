package tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import org.testng.annotations.Test;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;


public class Serilization_Deserilization {
	@Test(priority=0)
	public void validate_serilization() throws JsonProcessingException
	{
		Create_User_Data cud = new Create_User_Data();
		cud.setJob("morpheus");
		cud.setName("leader");
		
		ObjectMapper obj = new ObjectMapper();
		//Serilization - Convert Java Object/Pojo Class object into JSON Object
		String json_data = obj.writerWithDefaultPrettyPrinter().writeValueAsString(cud);
		System.out.println("json_data"+json_data);
		}
	
	@Test(priority=1)
	public void validate_Deserilization() throws JsonMappingException, JsonProcessingException
	{
		String data = "{\r\n"
				+ "    \"name\": \"morpheus\",\r\n"
				+ "    \"job\": \"leader\"\r\n"
				+ "}\r\n"
				+ "\r\n"
				+ "";
		
		ObjectMapper obj=new ObjectMapper();
		//De-Serilization - Convert  JSON Object into Java/POJO Class Object
		Create_User_Data csd = obj.readValue(data, Create_User_Data.class);
		System.out.println("Job\t"+csd.getJob());
		System.out.println("Name\t"+csd.name);
	}
}
