package burgerstella.api;

import static org.hamcrest.Matchers.is;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class AuthHelper {
    public static String getValidAccessToken(String baseUrl) {
        RestAssured.baseURI = baseUrl;

        UserAuth user = UserData.getUniqueUser();

        Response registerResponse = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(user.toJsonString())
                .when()
                .post("/api/auth/register")
                .then()
                .statusCode(200)
                .body("success", is(true)) // Работает после импорта
                .extract()
                .response();

        String rawToken = registerResponse.jsonPath().getString("accessToken");
        if (rawToken != null && rawToken.startsWith("Bearer ")) {
            return rawToken.substring(7);
        }
        return rawToken;
    }
}