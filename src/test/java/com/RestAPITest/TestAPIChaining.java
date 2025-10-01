package com.RestAPITest;

import static io.restassured.RestAssured.given;

import java.util.HashMap;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.RestAPITest.POJO.AuthPojo;
import com.RestAPITest.POJO.Booking;
import com.RestAPITest.POJO.BookingDates;

import io.restassured.response.Response;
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

public class TestAPIChaining {
	
	public int bid;
	public String tokenValue;
  
  @Test (priority = 1)
  public void createNewBooking() {
	  
	  //set the payload
	  BookingDates dates = new BookingDates();
	  dates.setCheckin("2025-09-20");
	  dates.setCheckout("2025-09-21");
	  
	  
	  Booking data = new Booking();
	  
	  data.setFirstname("Jainal");
	  data.setLastname("Panchal");
	  data.setTotalprice(123);
	  data.setDepositpaid(true);
	  data.setBookingdates(dates);
	  data.setAdditionalneeds("Lunch");
	  
	  Response res = given()
			  			.header("Content-Type","application/json")
			  			.body(data)
			  				.when().post("https://restful-booker.herokuapp.com/booking");
	  
	  Assert.assertEquals(res.getStatusCode(), 200);
	  System.out.println("Status code matched! " + res.getStatusCode());
	  
	  //get the response
	  res.then().log().body();
	  
	  //get bookingid 
	  bid = res.jsonPath().getInt("bookingid");
	  System.out.println("new booking created with id: " + bid);
  }
  
  @Test (priority = 2, dependsOnMethods = "createNewBooking")
  public void getBookingDetails()
  {
	  Response res = given()
			  			.when().get("https://restful-booker.herokuapp.com/booking/"+bid);
	  
	  //get the response
	  res.then().log().body();
	  System.out.println("Booking details with id: " + bid);
  }
  
  @Test (priority = 3)
  public void createToken()
  {
	  AuthPojo auth = new AuthPojo();
	  auth.setUsername("admin");
	  auth.setPassword("password123");
	  
	  Response res = given().header("Content-Type","application/json")
			  			.body(auth)
			  			.when().post("https://restful-booker.herokuapp.com/auth");
	  
	  //get response
	  res.then().log().body();
	  
	  //get token
	  tokenValue = res.jsonPath().getString("token");
	  System.out.println("Generated tokenvalue is: "+tokenValue);
  }
  
  
  @Test (priority = 4)
  public void updateFullBooking()
  {
	  System.out.println("Update booking with same id: " + bid);
	  
	  //set the payload
	  BookingDates dates = new BookingDates();
	  dates.setCheckin("2025-09-21");
	  dates.setCheckout("2025-09-22");
	  
	  
	  Booking data = new Booking();
	  
	  data.setFirstname("Priyal");
	  data.setLastname("Panchal");
	  data.setTotalprice(17400);
	  data.setDepositpaid(true);
	  data.setBookingdates(dates);
	  data.setAdditionalneeds("Dinner");
	  
	  Response res = given()
			  			.header("Content-Type","application/json")
			  			.header("Accept","application/json")
			  			.header("Cookie","token="+tokenValue)
			  			.body(data)
			  				.when().put("https://restful-booker.herokuapp.com/booking/"+bid);
	  
	  //get response
	  res.then().log().body();
	  
	  Assert.assertEquals(res.getStatusCode(), 200);
	  System.out.println("Status code matched!..." + res.getStatusCode());
  }
  
  @Test (priority = 5)
  public void updatePartialBooking()
  {
	  System.out.println("Partially update the booking with same bookingid: "+ bid);
	  
	  HashMap<String,Object> partialUpdate = new HashMap<String,Object>();
	  partialUpdate.put("firstname", "Jerry");
	  partialUpdate.put("lastname", "Brown");
	  
	  Response res = given()
			  			.header("Content-Type","application/json")
			  			.header("Accept","application/json")
			  			.header("Cookie","token="+tokenValue)
			  			.body(partialUpdate)
			  				.when().patch("https://restful-booker.herokuapp.com/booking/"+bid);
	  
	  //get response
	  res.then().log().body();
	  
	  Assert.assertEquals(res.getStatusCode(), 200);
	  System.out.println("Status code matched!..." + res.getStatusCode());
  }
  
  @Test (priority = 6)
  public void deleteBooking()
  {
	  System.out.println("Delete booking with same id: " + bid);
	  
	  Response res = given()
			  			.header("Content-Type","application/json")
			  			.header("Cookie","token="+tokenValue)
			  				.when().delete("https://restful-booker.herokuapp.com/booking/"+bid);
	  
	  //get response
	  System.out.println("Booking deleted for id: " + bid);
	  res.then().log().status();
  }
}
