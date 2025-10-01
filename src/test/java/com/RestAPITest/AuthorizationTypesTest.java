package com.RestAPITest;

import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
/*
 * given(): Set prerequisite
 * --------------------------------------
 * header, cookie, query parameter and path parameter, request payload, authorization
 * 
 * when(): request type + endpoint
 * --------------------------------------
 * GET, POST, PUT, PATCH, DELETE
 * 
 * then(): validate response
 * --------------------------------------
 * status code, message, response time, response payload, header, cookies
 */

public class AuthorizationTypesTest {
  @Test
  public void testBasicAuth() 
  {
	  //algorithm: Base64
	Response res = given()
					.auth().basic("postman", "password")
					.when().get("https://postman-echo.com/basic-auth");
	
	res.then().log().body();
  }
  
  @Test
  public void testDigestAuth()
  {
	  Response res = given().auth().digest("postman", "password")
	  .when().get("https://postman-echo.com/digest-auth");
	  
	  res.then().log().body();
  }
  
  @Test
  public void testBearerToken()
  {
	  Response res = given()
			  			.header("Content-Type","application/json")
			  			.header("Accept","application/json")
			  			.header("Authorization","Bearer 2504b4cc86e8e1d1e2850efb74beec5622c5bb2cdb5207cbe4992e1ef47f2916")
			  				
			  			.when().get("https://gorest.co.in/public/v2/users");
	  
	  res.then().log().body();
  }  
  
  @Test
  public void testOAuth20()
  {
	  String ghToken = "<github_token>";
	  
	  Response res = given().auth().oauth2(ghToken)
	  .when().get("https://api.github.com/users/repos");
	  
	  res.then().log().body();
  }
}
