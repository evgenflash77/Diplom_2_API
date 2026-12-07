package create.user;

import burgerstella.api.UserAuth;
import burgerstella.api.UserData;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.hamcrest.Matchers.*;

public class CreatelUserTest {
    private UserAuth currentUser;

    @Before
    public void setup() {
        RestAssured.baseURI = UserData.getBaseUrl();
        currentUser = null;
    }

    @Test
    public void shouldSuccessfullyRegisterNewUser() {
        UserAuth user = UserData.getUniqueUser();

        Response response = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(user.toJsonString())
                .when()
                .post("/api/auth/register")
                .then()
                .statusCode(200)
                .body("success", is(true))
                .body("user.email", equalTo(user.getEmail()))
                .extract()
                .response();

        String accessToken = response.jsonPath().getString("accessToken");
        String refreshToken = response.jsonPath().getString("refreshToken");

        UserData.setTokens(accessToken, refreshToken);
        currentUser = user;

        assert accessToken != null && !accessToken.isEmpty();
        assert refreshToken != null && !refreshToken.isEmpty();
    }

    @After
    public void tearDown() {
        if (currentUser != null && UserData.getAccessToken() != null) {
            // ВАЖНО: accessToken уже содержит "Bearer ", поэтому НЕ добавляем его снова!
            RestAssured.given()
                    .header("Authorization", UserData.getAccessToken())
                    .when()
                    .delete("/api/auth/user")
                    .then()
                    .statusCode(202)
                    .body("success", is(true));
        }
    }
}