package NewAPITesting;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;

public class FirstGetTest {

	@Test
	public void getPostShouldReturn200() {
		given()
		   .baseUri("https://jsonplaceholder.typicode.com")
		 
		.when()
		     .get("/posts/1")
		   
		.then()
		     .statusCode(200)
		     .body("id",equalTo(1));
	}

	@Test
	public void getPostAndInspectResponse() {
		Response response = given()
				                .baseUri("https://jsonplaceholder.typicode.com")
				            .when()
				                 .get("/posts/1");
		

		System.out.println(response.getStatusCode());
		System.out.println(response.getTime() + " ms");
		System.out.println(response.getHeader("Content-Type"));
		response.prettyPrint();

		Assert.assertEquals(response.getStatusCode(), 200);
	}
}
