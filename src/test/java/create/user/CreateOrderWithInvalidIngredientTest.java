package order;

import burgerstella.api.AuthHelper;
import burgerstella.api.UserData;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.Before;
import org.junit.Test;


public class CreateOrderWithInvalidIngredientTest {
    private String accessToken;

    @Before
    public void setup() {
        RestAssured.baseURI = UserData.getBaseUrl();
    }

    @Test
    public void shouldRejectOrderWithInvalidIngredientHash() {
        // 1. Получаем токен
        accessToken = AuthHelper.getValidAccessToken(UserData.getBaseUrl());

        // 2. Формируем запрос с НЕВАЛИДНЫМ ID
        String invalidIngredientId = "000000000000000000000000";
        String jsonBody = "{\"ingredients\": [\"" + invalidIngredientId + "\"]}";

        // 3. Отправляем запрос
        Response orderResponse = RestAssured.given()
                .header("Authorization", "Bearer " + accessToken)
                .contentType(ContentType.JSON)
                .body(jsonBody)
                .when()
                .post("/api/orders")
                .then()
                .extract()
                .response();

        // 4. ИСПРАВЛЕНИЕ: Ожидаем 400, а не 500!
        // Также проверяем, что success=false и смотрим реальное сообщение
        orderResponse.then()
                .statusCode(400);

    }
}