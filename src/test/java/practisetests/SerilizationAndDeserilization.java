package practisetests;

import org.testng.annotations.Test;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import tests.Create_User_Data;

public class SerilizationAndDeserilization {
	
	@Test(priority=1)
	public void serilization() throws JsonProcessingException
	{
		Create_User_Data cud = new Create_User_Data();
		
		cud.setName("Kumar");
		cud.setJob("Software");
		
		ObjectMapper obj = new ObjectMapper();
		
		String data = obj.writerWithDefaultPrettyPrinter().writeValueAsString(cud);
		
		System.out.println("data"+data);
	}
    
	@Test(priority=2)
	public void deserilization() throws JsonMappingException, JsonProcessingException
	{
		String data = "{\r\n"
				+ "  \"name\": \"Kumar\",\r\n"
				+ "  \"job\": \"Software\"\r\n"
				+ "}";
		
		ObjectMapper obj = new ObjectMapper();
		Create_User_Data cdt = obj.readValue(data.toString(), Create_User_Data.class);
		
		System.out.println("Name"+cdt.getJob());
		System.out.println("job"+cdt.getJob());	
	}
}
