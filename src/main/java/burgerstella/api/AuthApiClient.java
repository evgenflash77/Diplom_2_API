package burgerstella.api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class AuthApiClient {
    public static Response registerUser(String baseUrl, UserAuth user) {
        RestAssured.baseURI = baseUrl;
        return RestAssured.given()
                .contentType(ContentType.JSON)
                .body(user.toJsonString())
                .when()
                .post("/api/auth/register");
    }

    public static Response loginUser(String baseUrl, UserAuth user) {
        RestAssured.baseURI = baseUrl;
        return RestAssured.given()
                .contentType(ContentType.JSON)
                .body(user.toJsonString())
                .when()
                .post("/api/auth/login");
    }
}