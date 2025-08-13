package testcases;
import pojo.Product;
import routes.Routes;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payloads;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.MatcherAssert.assertThat;
import java.util.List;



public class ProductTests extends BaseClass 
{  // Test_Case:-1 Retrive all the product from the ProductList
	@Test
	public void getAllProduct() 
   {
	   
	   given()
	    
	   .when()
	     .get(Routes.GET_ALL_PRODUCTS)
	   .then()
	     .statusCode(200)
	     .body("size()", greaterThan(0));   
   }
	
	 // Test_Case:-2 Get the product from the ID
	@Test
   public void getSinelProductById() 
	{
		int productid=configReader.getIntProperty("productId");
		
		given()
		  .pathParam("id", productid)
		 
		.when()
		  .get(Routes.GET_PRODUCT_BY_ID)
		.then()
		 .statusCode(200)
		 .log().body();
	}
	
	 // Test_Case 3:-Retrive The data by using Limit
	@Test
	public void getDataByUsingLimit() 
	{
		
		given()
		  .pathParam("limit", 3)
		 
		.when()
		  .get(Routes.GET_PRODUCTS_WITH_LIMIT)
		.then()
		 .statusCode(200)
		 .log().body()
		 .body("size()", lessThanOrEqualTo(3));
	}
	
	 // Test_Case 4:-Retrive all the product by desc order
	@Test
	public void getProductByDescOrder() 
	{
		
		Response res=given()
		  .pathParam("order", "desc")
		 
		.when()
		  .get(Routes.GET_PRODUCTS_SORTED)
		.then()
		 .statusCode(200)
		 .extract().response();
		
		List<Integer>ProductID=res.jsonPath().getList("id",Integer.class);
		
		assertThat(IsSortedDescending(ProductID),is(true));
	}
	
	 // Test_Case 5:-Retrive all the product by Asc order
		@Test
		public void getProductByAscOrder() 
		{
			
			Response res=given()
			  .pathParam("order", "asc")
			 
			.when()
			  .get(Routes.GET_PRODUCTS_SORTED)
			.then()
			 .statusCode(200)
			 .extract().response();
			
			List<Integer>ProductID=res.jsonPath().getList("id",Integer.class);
			
			assertThat(IsSortedAscending(ProductID),is(true));
		}
		
		// Test_Case 6:-Retrive all the product by Catagories 
		@Test
		public void getProductByCatagories() 
		{
			given()
			.when()
			 .get(Routes.GET_ALL_CATEGORIES)
			.then()
			 .statusCode(200)
			 .body("size()",greaterThan(0));
			
		}
	
		// Test_Case 7:-Retrive all the product by specific Item--->electronics 
		@Test
		public void getProductByCatagoriesElectronic() 
		{
			given()
			 .pathParam("category", "electronics")
			.when()
			 .get(Routes.GET_PRODUCTS_BY_CATEGORY)
			.then()
			 .statusCode(200)
			 .body("size()", greaterThan(0))
			 .body("category", everyItem(notNullValue()))
			 .body("category", everyItem(equalTo("electronics"))).log().body();
			
		}
		// Test_Case 8:-Create New Product  
		@Test
		public void createProduct() 
		
		{        Product newproduct=Payloads.Product_Payloads() ;  
			
			int ID=given()
			.contentType(ContentType.JSON)
			.body(newproduct)
			  
			.when()
			  .post(Routes.CREATE_PRODUCT)
			.then()
			 .statusCode(201)
			 .body("id",notNullValue())
			 .body("title", equalTo(newproduct.getTitle()))
			 .log().all()
			 .extract().jsonPath().getInt("id");
			 
			
			System.out.println("The id is------->"+ID);
			
		}
		// Test_Case 9:-Update the information  
		@Test
		public void updateProduct() 	
		{   Product newproduct=Payloads.Product_Payloads() ; 
		
		int ProductID=configReader.getIntProperty("productId");
			
			given()
			.contentType(ContentType.JSON)
			.body(newproduct)
			.pathParam("id",ProductID)  
			.when()
			  .put(Routes.UPDATE_PRODUCT)
			.then()
			 .statusCode(200)
			 .body("title", equalTo(newproduct.getTitle()))
			 .log().body();	
			
		}
		
		// Test_Case 10:-Delete the Product  
		@Test
		public void deleteProduct() 	
		{    
		
		int ProductID=configReader.getIntProperty("productId");
			
			given()		
			.pathParam("id",ProductID)  
			.when()
			  .delete(Routes.DELETE_PRODUCT)
			.then()
			 .statusCode(200);
			
		}
}
