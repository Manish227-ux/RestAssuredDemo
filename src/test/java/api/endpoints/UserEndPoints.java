package api.endpoints;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import api.payload.User;

public class UserEndPoints {
	
	public static Response createUser(User payload){
		
		Response resp = given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(payload)
		.when()
			.post(Routes.postURL);	
		
		return resp;
		
	}
	
	
	public static Response retrieveUser(String username) {
		
		Response resp = given()
			.pathParam("username", username)
		.when()
			.get(Routes.getURL);
		
		return resp;
	}
	
	
	public static Response updateUser(User payload, String username){
		
		Response resp = given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.pathParam("username", username)
				.body(payload)
		.when()
			.put(Routes.updateURL);	
		
		return resp;
		
	}
	
	public static Response deleteUser(String username) {
		
		Response resp = given()
			.pathParam("username", username)
		.when()
			.delete(Routes.deleteURL);
		
		return resp;
	}

}
