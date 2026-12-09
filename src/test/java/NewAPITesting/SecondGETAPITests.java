package NewAPITesting;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import io.restassured.http.ContentType;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class SecondGETAPITests {

	/***{
		  "id": 1,
		  "name": "Leanne Graham",
		  "username": "Bret",
		  "email": "Sincere@april.biz",
		  "address": { "street": "Kulas Light",
		               "city": "Gwenborough" },
		   
		  "company": { "name": "Romaguera-Crona" }
		} ***/
	
		
	   @BeforeClass
	   public void setup() {
		   baseURI = "https://jsonplaceholder.typicode.com";
		    }

		    @Test
		    public void singleUserChecks() {
		        given()
		        .when()
		            .get("/users/1")
		        .then()
		            .statusCode(200)
		            .contentType(ContentType.JSON)
		            .time(lessThan(3000L))
		            .body("name", equalTo("Leanne Graham"))
		            .body("address.city", equalTo("Gwenborough"))
		            .body("company.name", startsWith("Romaguera"))
		            .body("email", containsString("@"))
		            .body("id", greaterThan(0))
		            .body("username", notNullValue());
		    }

		    @Test
		    public void listOfUsersChecks() {
		        given()
		        .when()
		            .get("/users")
		        .then()
		            .statusCode(200)
		            .body("size()", is(10))
		            .body("[0].name", equalTo("Leanne Graham"))
		            .body("name", hasItem("Ervin Howell"))
		            .body("email", everyItem(containsString("@")))
		            .body("id", hasSize(10));
		    }

		    @Test
		    public void filterWithQueryAndCondition() {
		        given()
		        .when()
		            .get("/posts")
		        .then()
		            .statusCode(200)
		            .body("findAll { it.userId == 1 }.size()", is(10))
		            .body("find { it.id == 2 }.userId", equalTo(1));
		    }

		    @Test
		    public void checkMultipleThingsInOneBody() {
		        given()
		        .when()
		            .get("/users/1")
		        .then()
		            .body("name", equalTo("Leanne Graham"),
		                  "username", equalTo("Bret"),
		                  "address.city", equalTo("Gwenborough"));
		    }
		}
