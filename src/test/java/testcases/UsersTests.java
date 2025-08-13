package testcases;
import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.is;

import java.util.List;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payloads;
import pojo.Users;
import routes.Routes;


public class UsersTests extends BaseClass
{
     @Test //Get all the users
	public static void testGetAllTheUsers() 
	{
		
		given()
		.when()
		  .get(Routes.GET_ALL_USERS)		  
		.then()
		  .statusCode(200)
		  .contentType(ContentType.JSON)
		  .body("size()", greaterThan(0));	
	}
     
     @Test  //Get user by id
 	public static void testGetUserByID() 
 	{
    	 int userid=configReader.getIntProperty("userId");
 		given()
 		  .pathParam("id",userid)
 		 
 		.when()
 		  .get(Routes.GET_USER_BY_ID)		  
 		.then()
 		  .statusCode(200)
 		  .log().body()
 		  .contentType(ContentType.JSON);
 		  
 	}
 	 
    @Test  //Get user with Limit
	public static void testGetUserWithLimit() 
	{
   	 
		given()
		  .pathParam("limit",3)
		 
		.when()
		  .get(Routes.GET_USERS_WITH_LIMIT)		  
		.then()
		  .statusCode(200)
		  .body("size()", equalTo(3))
		  .log().body();
		  
		  
	}
   @Test  //Sort the user with orders
   	public static void testGetUserWithOrder() 
   	{
      	 
   		Response responce=given()
   		  .pathParam("order","desc")   		 
   		.when()
   		  .get(Routes.GET_USERS_SORTED)		  
   		.then()
   		  .statusCode(200)
   		  .log().body().extract().response();
   		
   		List<Integer>useriddesc=responce.jsonPath().getList("id",Integer.class);
   				assertThat(IsSortedDescending(useriddesc), is(true));

   		
   	}
   @Test  //Sort the user with orders(asc)
   	public static void testGetUserWithOrderasc() 
   	{
      	 
   		Response responce=given()
   		  .pathParam("order","asc")   		 
   		.when()
   		  .get(Routes.GET_USERS_SORTED)		  
   		.then()
   		  .statusCode(200)
   		  .log().body().extract().response();
   		
   		List<Integer>useridasc=responce.jsonPath().getList("id",Integer.class);
   				assertThat(IsSortedAscending(useridasc), is(true));

   		
   	}
    
    
    
    @Test  //Create user
   	public static void createUser() 
   	{   Users user= Payloads.Users_Payloads();
      	 
   		int ID=given()
   		   .contentType(ContentType.JSON)
   		   .body(user)
   		.when()
   		  .post(Routes.CREATE_USER)		  
   		.then()
   		  .statusCode(201)
   		  .log().body().extract().jsonPath().getInt("id");
	
   	}
    
    
    @Test//Update user
   	public static void updateUser() 
   	{   Users UpdateUser= Payloads.Users_Payloads();
   	  int userid=configReader.getIntProperty("userId");
   		given()
   		   .contentType(ContentType.JSON)
   		   .pathParam("id", userid)
   		   .body(UpdateUser)
   		.when()
   		  .put(Routes.UPDATE_USER)		  
   		.then()
   		  .statusCode(200)
   		  .log().body()
   		  .body("username",equalTo(UpdateUser.getUsername()));
   		
	
   	}
    @Test
    public static  void deleteUser() 
    {   int userid=configReader.getIntProperty("userId");
    	given()
    	 .contentType(ContentType.JSON)
    	 .pathParam("id",userid )
    	.when()
    	 .delete(Routes.DELETE_USER)
    	.then()
    	 .statusCode(200);
    	 
    }
    
    
    
    
}
