package testcases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.is;

import java.util.List;

import org.testng.annotations.Test;
import static org.hamcrest.Matchers.notNullValue;
import static org.hamcrest.Matchers.greaterThan;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payloads;
import pojo.Cart;
import routes.Routes;
public class CartTests extends BaseClass 
{
//1:-Get All the items form cart
	@Test
   public void getAlllItems() 
   {
	   given()
	   .when()
	    .get(Routes.GET_ALL_CARTS)
	   .then()
	   .statusCode(200)
	   .body("size()", greaterThan(0));
   }    
	
	//2:-Get All the items form Cart_ID
		@Test
	   public void getItemsFromId() 
	   {  int CartID= configReader.getIntProperty("cartId");
		   given()
		   .pathParam("id",CartID)
		   .when()
		    .get(Routes.GET_CART_BY_ID)
		   .then()
		   .statusCode(200)
		   .body("size()", greaterThan(0));
	   }
		//3:-Get All the items with Limit
				@Test
			   public void getItemsWithLimit() 
			   {  
				   given()
				   .pathParam("limit",3)
				   .when()
				    .get(Routes.GET_CARTS_WITH_LIMIT)
				   .then()
				   .statusCode(200)
				   .log().body()
				   .body("size()",equalTo(3));
			   }
				
				//4:-Get All the items by dsc
				@Test
			   public void getItemsWithdDsc() 
			   {  
				  Response res=given()
				   .pathParam("order","dsc")
				   .when()
				    .get(Routes.GET_CARTS_SORTED)
				   .then()
				   .statusCode(200)
				   .log().body().extract().response();
				  
				List<Integer> idDsc=  res.jsonPath().getList("id",Integer.class);
				
				assertThat(IsSortedAscending(idDsc),is(true));
			   }
				//5:-Get All the items by dsc
			@Test
			   public void getItemsWithdAsc() 
			   {  
				  Response res=given()
				   .pathParam("order","asc")
				   .when()
				    .get(Routes.GET_CARTS_SORTED)
				   .then()
				   .statusCode(200)
				   .log().body().extract().response();
				  
				List<Integer> idAsc=  res.jsonPath().getList("id",Integer.class);
				
				assertThat(IsSortedAscending(idAsc),is(true));
			   }
				
				//6:-Get All the items within a range
				@Test
			   public void getItemsWithinRange() 
			   {      String startdate= configReader.getProperty("startdate");
			          String enddate= configReader.getProperty("enddate");
				  Response res=given()				   
				   .when()
				     .pathParam("startdate", startdate)
				     .pathParam("enddate", enddate)
				    .get(Routes.GET_CARTS_BY_DATE_RANGE)
				   .then()
				   .statusCode(200)
				   .log().body().extract().response();
				  //extract the dates from the responce
				 List<String> listOfDatest= res.jsonPath().getList("date");
				 validateCartDatesWithinRange(listOfDatest,startdate,enddate);
				 assertThat(validateCartDatesWithinRange(listOfDatest,startdate,enddate),is(true));
				 
			   }
				//7:-Get All the items form UserID
				@Test
			   public void getItemsFromUserId() 
			   {  int userId= configReader.getIntProperty("userId");
			   
				   given()
				   .pathParam("userId",userId)
				   .when()
				    .get(Routes.GET_USER_CART)
				   .then()
				   .statusCode(200)
				   .body("userId", everyItem(equalTo(userId)));
			   }
				//8:-Create Cart
				@Test
			   public void CreateCart() 
			   {  int userId= configReader.getIntProperty("userId");
			      Cart newCart=Payloads.cartPayload(userId);
			   
				   given()
				   .contentType(ContentType.JSON)
				   .body(newCart)
				   .when()
				    .post(Routes.CREATE_CART)
				   .then()
				   .statusCode(201)
				   .log().body()
				   .body("id",notNullValue())
				   .body("userId",notNullValue())
				   .body("products.size()",greaterThan(0));
			   }
				//9:-update Cart
				@Test
			   public void UpdateCart() 
			   
			   {  int userId= configReader.getIntProperty("userId");
			      int cartId=configReader.getIntProperty("cartId");
			      Cart UpdatenewCart=Payloads.cartPayload(userId);
			   
				   given()
				   .pathParam("id", cartId)
				   .contentType(ContentType.JSON)
				   .body(UpdatenewCart)
				   .when()
				    .put(Routes.UPDATE_CART)
				   .then()
				   .statusCode(200)
				   .log().body()
				   .body("id",equalTo(cartId))
				   .body("userId",notNullValue())
				   .body("products.size()",equalTo(1));
			   }
				//10:-Delete Cart
				@Test
			   public void DeleteCart() 
			   
			   {  
			      int cartId=configReader.getIntProperty("cartId");

				   given()
				   .pathParam("id", cartId)
			       .when()
				   .delete(Routes.DELETE_CART)
				   .then()
				    .statusCode(200);
				   
			   }
}
