package testcases;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;
import static org.hamcrest.Matchers.notNullValue;

import io.restassured.http.ContentType;
import payloads.Payloads;
import pojo.Login;
import routes.Routes;
public class LoginTests extends BaseClass 
{
	 @Test
		public void invalidTetstData()
		{   Login newPayloadsLogin=Payloads.loginPayload();
			given()
			 .contentType(ContentType.JSON)
			 .body(newPayloadsLogin)
			.when()
			  .post(Routes.Auth_Login)
			.then()
			 .statusCode(401)
			 .log().body()
			 .body(equalTo("username or password is incorrect"));
		}	
	 
	 
	 @Test
		public void validTetstData()
		{  // Login newPayloadsLogin=Payloads.loginPayload();
		String username= configReader.getProperty("username");
		String password= configReader.getProperty("password");
		Login login=new Login(username,password);
			given()
			 .contentType(ContentType.JSON)
			 .body(login)
			.when()
			  .post(Routes.Auth_Login)
			.then()
			 .statusCode(201)
			 .log().body()
			 .body("token",notNullValue());
			 
		}
}
