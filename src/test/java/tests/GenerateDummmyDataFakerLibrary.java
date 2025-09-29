package tests;

import org.testng.annotations.Test;
import com.github.javafaker.Faker;
public class GenerateDummmyDataFakerLibrary {
	@Test
	public void dummyDataGneerate()
	{
		Faker faker = new Faker();
		String FullName = faker.name().fullName();
		String FirstName = faker.name().firstName();
		String LastName = faker.name().lastName();
		
		System.out.print("FullName:\t"+FullName);
		System.out.println("FirstName:\t"+FirstName);
		System.out.println("LastName:\t"+LastName);
		
		String userName = faker.name().username();
		String password = faker.internet().password();
		
		System.out.println("UserName:\t"+userName);
		System.out.println("Password:\t"+password);
		
		String phoneNumber = faker.phoneNumber().cellPhone();
		String email = faker.internet().safeEmailAddress();
		
		System.out.println("phoneNumber:\t"+phoneNumber);
		System.out.println("email:\t"+email);	
		
		String Address = faker.address().fullAddress();
		System.out.println("Address:\t"+Address);
	}
}
