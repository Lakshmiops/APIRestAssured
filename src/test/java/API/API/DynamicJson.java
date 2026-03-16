package API.API;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import Files.Payload;
import Files.ReusableMethods;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class DynamicJson {
	
	@Test(dataProvider="BookData")
	public void addBook(String isbn, String aisle) throws IOException {
		RestAssured.baseURI="http://216.10.245.166";
		
		String response=given().header("Content-Type","application/json").body(Payload.addBookPayload(isbn, aisle))
		.when().post("Library/Addbook.php")
		.then().log().all().assertThat().statusCode(200).extract().response().asString();
		JsonPath js=ReusableMethods.rawToJson(response);
		String id=js.get("ID");
	}
	
	@DataProvider(name="BookData")
	public Object[][] getData() {
		return new Object[][] {{"uy8","779"},{"qyt","179"},{"vbt","199"}};
	}
}
