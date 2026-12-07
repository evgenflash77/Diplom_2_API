package login.user;

import burgerstella.api.UserAuth;
import burgerstella.api.UserData;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.Before;
import org.junit.Test;

public class LoginExistingUserTest {
    @Before
    public void setup() {
        RestAssured.baseURI = UserData.getBaseUrl();
    }

    @Test
    public void shouldSuccessfullyLoginWithExistingUser() {

        UserAuth existingUser = UserData.getRegisteredUser();


        RestAssured.given()
                .contentType(ContentType.JSON)
                .body(existingUser.toJsonString())
                .when()
                .post("/api/auth/login")
                .then()
                .statusCode(200);
    }

}
