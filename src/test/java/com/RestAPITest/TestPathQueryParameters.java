package com.RestAPITest;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;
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

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class TestPathQueryParameters {
  @Test
  public void testParameters() 
  {
	  
	  //https://api.restful-api.dev/objects?id=3&id=5&id=10
	  //Baseurl: https://api.restful-api.dev
	  //Path parameter: /objects
	  //Query parameter: id=3, id=5, id=10
	  
	  RestAssured.baseURI="https://api.restful-api.dev";
	  
	  Response res = given()
			  			.pathParam("path","objects")
			  			.queryParam("id", 3)
			  			.queryParam("id", 5)
			  			.queryParam("id", 10)
			  			
			  			.when()  //.get("https://api.restful-api.dev/objects?id=3&id=5&id=10"); //1. Full URL at 1 shot
			  			         //.get("https://api.restful-api.dev/{path}");                  //2. Baseurl as it is, path and query params separately
			  					   .get("/{path}");                                             //3. storing baseurl
	  
	  //print response
	  res.then().log().body();
  }
}
