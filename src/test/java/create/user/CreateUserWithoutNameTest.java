package create.user;

import burgerstella.api.UserAuth;
import burgerstella.api.UserData;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.Before;
import org.junit.Test;

public class CreateUserWithoutNameTest {
    @Before
    public void setup() {
        RestAssured.baseURI = UserData.getBaseUrl();
    }

    @Test
    public void shouldRejectRegistrationWithoutName() {
        UserAuth validUser = UserData.getRegisteredUser();
        UserAuth userWithoutName = new UserAuth(validUser.getEmail(), validUser.getPassword(), null);

        RestAssured.given()
                .contentType(ContentType.JSON)
                .body(userWithoutName.toJsonString())
                .when()
                .post("/api/auth/register")
                .then()
                .statusCode(403);
    }
}