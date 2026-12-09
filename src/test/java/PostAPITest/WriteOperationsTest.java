package PostAPITest;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import io.restassured.http.ContentType;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class WriteOperationsTest {

    @BeforeClass
    public void setup() {
        baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    public void createPostWithJsonText() {
        String body = """
            {
              "title": "My first post",
              "body": "Hello API world",
              "userId": 1
            }
            """;

        given()
            .contentType(ContentType.JSON)
            .body(body)
        .when()
            .post("/posts")
        .then()
            .statusCode(201)
            .body("title", equalTo("My first post"))
            .body("id", notNullValue());
    }

    @Test
    public void createPostWithMap() {
        Map<String, Object> payload = new HashMap<>();
        payload.put("title", "Post from a Map");
        payload.put("body", "Maps are handy");
        payload.put("userId", 7);

        given()
            .contentType(ContentType.JSON)
            .body(payload)
        .when()
            .post("/posts")
        .then()
            .statusCode(201)
            .body("userId", equalTo(7));
    }

    @Test
    public void createPostFromFile() {
        File file = new File("src/test/resources/newPost.json");

        given()
            .contentType(ContentType.JSON)
            .body(file)
        .when()
            .post("/posts")
        .then()
            .statusCode(201);
    }

    @Test
    public void updateWholePostWithPut() {
        given()
            .contentType(ContentType.JSON)
            .body("{\"id\":1,\"title\":\"New title\",\"body\":\"New body\",\"userId\":1}")
        .when()
            .put("/posts/1")
        .then()
            .statusCode(200)
            .body("title", equalTo("New title"));
    }

    @Test
    public void updatePartOfPostWithPatch() {
        given()
            .contentType(ContentType.JSON)
            .body("{\"title\":\"Only the title changed\"}")
        .when()
            .patch("/posts/1")
        .then()
            .statusCode(200)
            .body("title", equalTo("Only the title changed"));
    }

    @Test
    public void deletePost() {
        given()
        .when()
            .delete("/posts/1")
        .then()
            .statusCode(200);
    }
}
