package create.user;

import burgerstella.api.UserAuth;
import burgerstella.api.UserData;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.Before;
import org.junit.Test;

public class CreateUserWithoutEmailTest {
    @Before
    public void setup() {
        RestAssured.baseURI = UserData.getBaseUrl();
    }

    @Test
    public void shouldRejectRegistrationWithoutEmail() {

        UserAuth validUser = UserData.getRegisteredUser();


        UserAuth userWithoutEmail = new UserAuth("", validUser.getPassword(), validUser.getName());

        RestAssured.given()
                .contentType(ContentType.JSON)
                .body(userWithoutEmail.toJsonString())
                .when()
                .post("/api/auth/register")
                .then()
                .statusCode(403);
    }
}