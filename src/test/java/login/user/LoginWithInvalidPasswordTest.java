package login.user;
import static org.hamcrest.Matchers.is;

import burgerstella.api.UserData;
import burgerstella.api.UserRegistration;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.Before;
import org.junit.Test;

public class LoginWithInvalidPasswordTest {

        @Before
        public void setup() {
            RestAssured.baseURI = UserData.getBaseUrl();
        }

        @Test
        public void shouldRejectLoginWithInvalidPassword() {
            UserRegistration badCredentials = UserData.getInvalidPasswordCredentials();

            RestAssured.given()
                    .contentType(ContentType.JSON)
                    .body(badCredentials.toJson())
                    .when()
                    .post("/api/auth/login")
                    .then()
                    .statusCode(401);

        }
    }

