package login.user;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.equalTo;
import burgerstella.api.UserAuth;
import burgerstella.api.UserData;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.Before;
import org.junit.Test;

public class LoginExistingUserTest {
    private UserAuth testUser;

    @Before
    public void setup() {
        RestAssured.baseURI = UserData.getBaseUrl();

        testUser = UserData.getUniqueUser();
        registerUser(testUser);
    }


    private void registerUser(UserAuth user) {
        RestAssured.given()
                .contentType(ContentType.JSON)
                .body(user.toJsonString())
                .when()
                .post("/api/auth/register")
                .then()
                .statusCode(200)
                .body("success", is(true))
                .body("user.email", equalTo(user.getEmail()));
    }

    @Test
    public void shouldSuccessfullyLoginWithExistingUser() {
        RestAssured.given()
                .contentType(ContentType.JSON)
                .body(testUser.toJsonString())
                .when()
                .post("/api/auth/login")
                .then()
                .statusCode(200);
    }
}