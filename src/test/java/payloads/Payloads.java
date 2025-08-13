package payloads;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Random;

import com.github.javafaker.Faker;

import pojo.Address;
import pojo.Cart;
import pojo.CartProduct;
import pojo.Geolocation;
import pojo.Login;
import pojo.Name;
import pojo.Product;
import pojo.Users;

public class Payloads 
{   
	private static final Faker faker=new Faker();
	private static final String Catagories[]= {"electronics","furniture","clothing","books","beauty"};
	private static final Random ran=new Random();

	public static Product Product_Payloads() 
	{
		
		String name=faker.commerce().productName();
		Double price=Double.parseDouble(faker.commerce().price());
		String description=faker.lorem().sentence();
		String image="https://i.pravatar.cc/100";
		String category=Catagories[ran.nextInt(Catagories.length)];
		
		new Product(name, price,description,image,category);
	
		return new Product(name, price,description,image,category);
		
	}
	
	public static Users Users_Payloads() 
	{/*fields:
{
    id:20,
    email:String,
    username:String,
    password:String,
    name:{
        firstname:String,
        lastname:String
        },
    address:{
    city:String,
    street:String,
    number:Number,
    zipcode:String,
    geolocation:{
        lat:String,
        long:String
        }
    },
    phone:String
}*/
		String email=faker.internet().emailAddress();
		String username=faker.name().username();
		String password=faker.internet().password();
		String phone=faker.phoneNumber().cellPhone();
		
		//name object
		String firstname=faker.name().firstName();
		String lastname=faker.name().lastName();		
		Name name=new Name(firstname,lastname);
		
 //Geolocation
	    
	    String lat=faker.address().latitude();
	    String lng=faker.address().longitude();
	    
	    Geolocation geolocation=new Geolocation(lat,lng);
		
		//Address
	    String city=faker.address().city();
	    String street=faker.address().streetName();
	    int number=ran.nextInt();
	    String zipcode=faker.address().zipCode();
	    Address address=new Address(city,street,number,zipcode,geolocation);
	    
	    //users
	    
	    Users users=new Users(email,username,password,name,address,phone);
	    return users;
	   
	}
	
	
	//Cart
	public static Cart cartPayload(int userId) {
        List<CartProduct> products = new ArrayList<>();
        
        
        // Adding one random product to the cart
        int productId = ran.nextInt(100);
        int quantity = ran.nextInt(10) + 1;
               
        CartProduct cartProduct= new CartProduct(productId, quantity);
        products.add(cartProduct);

        
        //new Date()  ----> Returns date like  Wed Feb 19 13:17:45 IST 202
        // We need to convert this to "yyyy-MM-dd" format in String 
        
         SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);// Define output date format
         String date = outputFormat.format(new Date());//Converting to String
	    
        return new Cart(userId, date, products);
    }

	//Login
	public static Login loginPayload()
	{
		String username=faker.name().username();
		String password=faker.internet().password();
		Login login=new Login(username,password);
		return login;
	}	
}
