package create.user;

import burgerstella.api.UserAuth;
import burgerstella.api.UserData;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.Before;
import org.junit.Test;
import static org.hamcrest.Matchers.*;

public class CreateRegisteredUserTest {
    private UserAuth testUser;

    @Before
    public void setup() {
        RestAssured.baseURI = UserData.getBaseUrl();
        // Создаём уникального пользователя ПЕРЕД тестом — гарантируем его существование
        testUser = UserData.getUniqueUser();
        registerUser(testUser); // Регистрируем — теперь он точно в системе
    }

    /**
     * Регистрирует пользователя, проверяя успех операции.
     */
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
    public void shouldRejectRegistrationOfExistingUser() {
        // Пытаемся зарегистрировать того же пользователя повторно
        RestAssured.given()
                .contentType(ContentType.JSON)
                .body(testUser.toJsonString())
                .when()
                .post("/api/auth/register")
                .then()
                .statusCode(403); // Ожидается запрет — пользователь уже есть
    }
}