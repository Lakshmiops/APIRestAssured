package API.API;

import org.testng.Assert;

import Files.Payload;
import Files.ReusableMethods;
import io.restassured.path.json.JsonPath;

public class ComplexJson {
	
	public static void main(String args[]) {
		JsonPath js=ReusableMethods.rawToJson(Payload.courseDetails());
		//1. Print No of courses returned by API
		int count=js.getInt("courses.size()");
		System.out.println(count);

		//2.Print Purchase Amount
		int purchaseAmount=js.getInt("dashboard.purchaseAmount");
		System.out.println(purchaseAmount);
		
		//3. Print Title of the first course
		String firstCourseTitle=js.getString("courses[0].title");
		System.out.println(firstCourseTitle);

		//4. Print All course titles and their respective Prices
		for(int i=0;i<count;i++) {
			String courseTitle=js.getString("courses["+i+"].title");
			String price=js.get("courses["+i+"].price").toString();
			System.out.println(courseTitle);
			System.out.println(price);
			
		}

		//5. Print no of copies sold by RPA Course
		for(int i=0;i<count;i++) {
			String courseTitle=js.getString("courses["+i+"].title");
			if(courseTitle.equalsIgnoreCase("RPA")) {
				System.out.println(js.get("courses["+i+"].copies").toString());
				//System.out.println(js.get("courses["+i+"].copies"));
			}
		}

		//6. Verify if Sum of all Course prices matches with Purchase Amount
		int sum=0;
		for(int i=0;i<count;i++) {
			int price=js.getInt("courses["+i+"].price");
			int copy=js.getInt("courses["+i+"].copies");
			sum+=price*copy;
		}
		System.out.println(sum);
		Assert.assertEquals(purchaseAmount, sum);
		
	}

}
