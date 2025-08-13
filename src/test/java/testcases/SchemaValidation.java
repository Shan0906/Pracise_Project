package testcases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.greaterThan;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import routes.Routes;

public class SchemaValidation extends BaseClass
{

	@Test
	   public void schemaValidationProduct() 
		{
			int productid=configReader.getIntProperty("productId");
			
			given()
			  .pathParam("id", productid)	 
			.when()
			  .get(Routes.GET_PRODUCT_BY_ID)
			.then()
			.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("productSchema.json"));
		}
	
    @Test  //Get user by id
	public static void schemaValidationUser() 
	{
   	 int userid=configReader.getIntProperty("userId");
		given()
		  .pathParam("id",userid)
		 
		.when()
		  .get(Routes.GET_USER_BY_ID)		  
		.then()
		  .statusCode(200)
		  .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("userSchema.json"));
	  
	}
	@Test
	   public void schemaValidationCart() 
	   {  int CartID= configReader.getIntProperty("cartId");
		   given()
		   .pathParam("id",CartID)
		   .when()
		    .get(Routes.GET_CART_BY_ID)
		   .then()
		   .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("cartSchema.json"));
	   }
}
