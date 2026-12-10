package create.user;

import burgerstella.api.AuthApiClient;
import burgerstella.api.UserAuth;
import burgerstella.api.UserData;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.apache.http.HttpStatus;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.hamcrest.Matchers.*;

public class CreateUserTest {
    private UserAuth currentUser;

    @Before
    public void setup() {
        RestAssured.baseURI = UserData.getBaseUrl();
        currentUser = null;
    }

    @Test
    public void shouldSuccessfullyRegisterNewUser() {
        UserAuth user = UserData.getUniqueUser();

        Response response = AuthApiClient.registerUser(UserData.getBaseUrl(), user)
                .then()
                .statusCode(HttpStatus.SC_OK)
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