package com.RestAPITest;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.RestAPITest.POJO.AuthPojo;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Serialization_Deserialization {
		/*
	   * Serialization: POJO to JSON
	   * Deserialization: JSON to POJO
	   */
  @Test
  public void testSerialization() throws JsonProcessingException {
	  
	  AuthPojo auth = new AuthPojo();
	  auth.setUsername("Jainal");
	  auth.setPassword("Jainal123");
	  
	  //create object of ObjectMapper class
	  ObjectMapper obj = new ObjectMapper();
	  
	  String jsonValue = obj.writerWithDefaultPrettyPrinter().writeValueAsString(auth);
	  System.out.println(jsonValue);
	  
  }
  
  @Test
  public void testDeserialization() throws JsonMappingException, JsonProcessingException
  {
	  String jsonValue = "{\n"
	  		+ "  \"username\" : \"Jainal\",\n"
	  		+ "  \"password\" : \"Jainal123\"\n"
	  		+ "}";
	  
	  //create object of ObjectMapper class
	  ObjectMapper obj = new ObjectMapper();
	  AuthPojo pojo = obj.readValue(jsonValue, AuthPojo.class);
	  
	  String actUsername = pojo.getUsername();
	  Assert.assertEquals(actUsername, "Jainal");
	  System.out.println("Test pass as username matched!" + actUsername);
  }
}
