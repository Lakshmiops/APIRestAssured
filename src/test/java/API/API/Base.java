package API.API;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.Assert;

import Files.Payload;
import Files.ReusableMethods;

public class Base {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		/*Add place API. get the placeid from response. Store it in a variable
		update the place id in update api
		call the get api
		*/
		RestAssured.baseURI="https://rahulshettyacademy.com";
		
		String response=given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
		.body(new String(Files.readAllBytes(Paths.get("C:\\Users\\Lakshmi Priya\\OneDrive\\Desktop\\Lakshmi\\Udemy\\API\\stat.json"))))
		.when().post("maps/api/place/add/json")
		.then().assertThat().statusCode(200).body("scope",equalTo("APP"))
		.header("Server", equalTo("Apache/2.4.52 (Ubuntu)")).extract().response().asString();
		System.out.println(response);
		
		JsonPath js=ReusableMethods.rawToJson(response);
		String place_Id=js.getString("place_id");
		System.out.println(place_Id);
		
		//update API
		String newAddress="Summer Walk,Africa";
		given().queryParam("key", "qaclick123").header("Content-Type","application/json")
		.body("{\r\n"
				+ "\"place_id\":\""+place_Id+"\",\r\n"
				+ "\"address\":\""+newAddress+"\",\r\n"
				+ "\"key\":\"qaclick123\"\r\n"
				+ "}\r\n"
				+ "")
		.when().put("/maps/api/place/update/json")
		.then().log().all().assertThat().statusCode(200).body("msg", equalTo("Address successfully updated"));
		
		//Get API
		String res=given().log().all().queryParam("key", "qaclick123").queryParam("place_id", place_Id).header("Content-Type","application/json")
		.when().get("/maps/api/place/get/json")
		.then().log().all().assertThat().statusCode(200).extract().response().asString();
		
		JsonPath js1=ReusableMethods.rawToJson(res);
		String address=js1.getString("address");
		Assert.assertEquals(address, newAddress);
	}

}
