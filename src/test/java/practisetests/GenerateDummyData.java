package practisetests;

import org.testng.annotations.Test;
import com.github.javafaker.Faker;
public class GenerateDummyData {
	@Test
	public void generateData()
	{
		Faker faker =  new Faker();
		
		String FullName = faker.name().fullName();
		String FirstName = faker.name().firstName();
		String LastName = faker.name().lastName();
		
		String UserName = faker.name().name();
		
		String Email = faker.internet().emailAddress();
		String Pasword = faker.internet().password();
		
		String Address = faker.address().cityName();
		
		System.out.println("FullName:\t"+FullName);
		System.out.println("FirstName: \t"+FirstName);
		System.out.println("LastName: \t"+LastName);
		System.out.println("UserName: \t"+UserName);
		System.out.println("Email: \t"+Email);
		System.out.println("Pasword: \t"+Pasword);
		System.out.println("Address: \t"+Address);
	}

}
