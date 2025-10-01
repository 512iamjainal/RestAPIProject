package com.RestAPITest;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class TestGETAPIUsingNonBDD {
  @Test
  public void testSingleObject() {
	  
	  /* 
	   * RestAssured is class in RestAssured framework
	   * Response is interface in RestAssured framework
	   * */
	  
	  Response res = RestAssured.get("https://api.restful-api.dev/objects/7");
	  
	  System.out.println("Status code is: " + res.getStatusCode());
	  System.out.println("Status message/line is: " + res.getStatusLine());
	  System.out.println("Response time is: "+ res.getTimeIn(TimeUnit.MILLISECONDS));
	  
	  System.out.println("----Response Payload in Text format(RAW)----");
	  System.out.println(res.asString());
	  
	  System.out.println("----Response Payload in JSON format----");
	  System.out.println(res.asPrettyString());
	  
  }
  
  @Test
  public void testSingleUser() 
  {
	Response res = RestAssured.given().header("x-api-key","reqres-free-v1").get("https://reqres.in/api/users/2");  
	  
	int statusCode = res.getStatusCode();
	
	System.out.println("Actual code: " + res.getStatusCode());
	//validate status code should be 200
	Assert.assertEquals(statusCode, 200);
	System.out.println("Status code matched!..."+statusCode);
	
	System.out.println(res.asPrettyString());
	
	System.out.println("-------------JSON validation---------------");
	/*
	 * pm.response.json();
	 * RestAssured:'
	 * res.jsonPath().getInt("json path")
	 * res.jsonPath().getString("json path")
	 * */
	
	//validate id should be 2
	
	int id = res.jsonPath().getInt("data.id");
	Assert.assertEquals(id, 2);
	System.out.println("Id is: "+id);
	
	//validate email
	String actEmail = res.jsonPath().getString("data.email");
	String expEmail = "@reqres.in";
	
	Assert.assertTrue(actEmail.contains(expEmail));
	System.out.println("Email id is: " + actEmail);
  }
  
  @Test
  public void testListUser()
  {
	  Response res = RestAssured.given().header("x-api-key","reqres-free-v1").get("https://reqres.in/api/users?page=2");
	  
	  System.out.println(res.asPrettyString());
	  
	  System.out.println("-------------JSON validation---------------");
	  
	  //page number should be 2
	  int pageNo = res.jsonPath().getInt("page");
	  Assert.assertEquals(pageNo, 2);
	  System.out.println("Page number matched!..."  + pageNo);
	  
	  //validate first name should be George for 5th object
	  String actFirstName =  res.jsonPath().getString("data[4].first_name");
	  String expFirstName = "George";
	  Assert.assertTrue(actFirstName.contains(expFirstName));
	  System.out.println("First name matched and is: "  + actFirstName);
	  
	  //get all ids
	  List<Integer>allIds =  res.jsonPath().getList("data.id");
	  System.out.println("Total ids are: "+allIds.size()); //6
	  
	  for(Integer id : allIds) {
		  System.out.println(id);
	  }
  }
  
  
  
  
  
}
