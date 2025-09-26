package api.test;

import org.testng.Assert;

import org.testng.annotations.Test;

import api.endpoints.UserEndPoints;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;


public class UserTests {
	
	
	@Test(priority = 1, dataProvider = "userData" , dataProviderClass = DataProviders.class)
	public void testPostUser(String id, String username, String firstName, String lastName, String email, String password, String phone ) {
		
		User payload = new User();
		
		payload.setId(id);
		payload.setUsername(username);
		payload.setFirstName(firstName);
		payload.setLastName(lastName);
		payload.setEmail(email);
		payload.setPassword(password);
		payload.setPhone(phone);
		
		
		Response resp = UserEndPoints.createUser(payload);
		
		resp.then().log().body();
		Assert.assertEquals(resp.getStatusCode(), 200);
		
		System.out.println("Created Username: " + payload.getUsername());

	}

	
	@Test(priority = 2, dataProvider = "username" , dataProviderClass = DataProviders.class)
	public void testDeleteUser(String username) {
		
		
		Response resp = UserEndPoints.deleteUser(username);
		
		resp.then().log().body();
		
		Assert.assertEquals(resp.getStatusCode(), 200);
	}
	

}
