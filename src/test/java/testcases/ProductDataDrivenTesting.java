package testcases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import pojo.Product;
import routes.Routes;

public class ProductDataDrivenTesting extends BaseClass 
{
    @Test(dataProvider="jsonDataProvider",dataProviderClass=utils.DataProviders.class)
	public void addProductwithset(Map<String,String>data)
	{
    	String title=data.get("title");
    	double price=Double.parseDouble(data.get("price"));
    	String description=data.get("description");
    	String image=data.get("image");
    	String category=data.get("category");
    	 Product newproduct=new Product(title,price,description,image,category);
			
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
			
			given()
			 .pathParam("id",ID )
			.when()
			  .delete(Routes.DELETE_PRODUCT)
			.then()
		       .statusCode(200);
			System.out.println("Deleted Product ID======> "+ ID);
		
	}
	
	
	
}
