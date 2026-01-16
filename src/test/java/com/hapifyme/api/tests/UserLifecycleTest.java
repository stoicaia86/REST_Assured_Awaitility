package com.hapifyme.api.tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

// Environment holder for global values
class TestEnvironment {
    private static String username;
    private static String userId;
    private static String authToken;

    public static void setUsername(String u) { username = u; }
    public static String getUsername() { return username; }

    public static void setUserId(String id) { userId = id; }
    public static String getUserId() { return userId; }

    public static void setAuthToken(String token) { authToken = token; }
    public static String getAuthToken() { return authToken; }
}

public class UserLifecycleTest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://test.hapifyme.com/api/"; // Change to your server URL
    }

    @Test(priority = 1)
    public void registerUser() {
        String username = "john_doe_" + System.currentTimeMillis();
        String password = "secret123";

        Response response = given()
                .contentType("application/json")
                .body("{\"username\":\"" + username + "\", \"password\":\"" + password + "\"}")
                .log().all()
                .when()
                .post("/users")
                .then()
                .log().all()
                .statusCode(201)
                .extract()
                .response();

        // Save username & user_id in environment
        TestEnvironment.setUsername(response.path("username"));
        TestEnvironment.setUserId(response.path("user_id"));

        System.out.println("Registered username: " + TestEnvironment.getUsername());
        System.out.println("Registered user_id: " + TestEnvironment.getUserId());
    }

    @Test(priority = 2)
    public void loginUser() {
        String username = TestEnvironment.getUsername();
        String password = "secret123";

        Response response = given()
                .contentType("application/json")
                .body("{\"username\":\"" + username + "\", \"password\":\"" + password + "\"}")
                .log().all()
                .when()
                .post("/login")
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .response();

        // Save auth token for future requests
        String token = response.path("token");
        TestEnvironment.setAuthToken(token);
        System.out.println("Auth token saved: " + token);
    }

    @Test(priority = 3)
    public void updateUser() {
        String userId = TestEnvironment.getUserId();
        String token = TestEnvironment.getAuthToken();

        given()
                .contentType("application/json")
                .header("Authorization", "Bearer " + token)
                .body("{\"email\":\"newemail@example.com\"}")
                .log().all()
                .when()
                .put("/users/" + userId)
                .then()
                .log().all()
                .statusCode(200)
                .body("email", equalTo("newemail@example.com"));
    }

    @Test(priority = 4)
    public void deleteUser() {
        String userId = TestEnvironment.getUserId();
        String token = TestEnvironment.getAuthToken();

        given()
                .header("Authorization", "Bearer " + token)
                .log().all()
                .when()
                .delete("/users/" + userId)
                .then()
                .log().all()
                .statusCode(204);

        System.out.println("User deleted: " + userId);
    }
}
