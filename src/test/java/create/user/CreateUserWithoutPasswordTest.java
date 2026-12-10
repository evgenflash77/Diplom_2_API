package create.user;

import burgerstella.api.UserAuth;
import burgerstella.api.UserData;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.Before;
import org.junit.Test;

public class CreateUserWithoutPasswordTest {
    @Before
public void setup() {
    RestAssured.baseURI = UserData.getBaseUrl();
}

    @Test
    public void shouldRejectRegistrationWithoutPassword() {

        UserAuth validUser = UserData.getRegisteredUser();
        UserAuth userWithoutPassword = new UserAuth(validUser.getEmail(),null, validUser.getName());

        RestAssured.given()
                .contentType(ContentType.JSON)
                .body(userWithoutPassword.toJsonString())
                .when()
                .post("/api/auth/register")
                .then()
                .statusCode(403);
}
}
