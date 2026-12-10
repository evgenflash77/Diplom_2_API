package create.user;

import burgerstella.api.UserAuth;
import burgerstella.api.UserData;
import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.apache.http.HttpStatus;
import org.junit.Before;
import org.junit.Test;
import static org.hamcrest.Matchers.*;

public class CreateRegisteredUserTest {
    private UserAuth testUser;

    @Before
    public void setup() {
        RestAssured.baseURI = UserData.getBaseUrl();
        testUser = UserData.getUniqueUser();
        registerUser(testUser); // Регистрируем пользователя перед тестом
    }

    @Step("Регистрация пользователя: {user.email}")
    private void registerUser(UserAuth user) {
        RestAssured.given()
                .contentType(ContentType.JSON)
                .body(user.toJsonString())
                .when()
                .post("/api/auth/register")
                .then()
                .statusCode(HttpStatus.SC_OK)
                .body("success", is(true))
                .body("user.email", equalTo(user.getEmail()));
    }

    @Test
    public void shouldRejectRegistrationOfExistingUser() {

        RestAssured.given()
                .contentType(ContentType.JSON)
                .body(testUser.toJsonString())
                .when()
                .post("/api/auth/register")
                .then()
                .statusCode(HttpStatus.SC_FORBIDDEN)
                .body("success", is(false))
                .body("message", is("User already exists"));
    }
}