package order;
import burgerstella.api.AuthHelper;
import burgerstella.api.UserData;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.Before;
import org.junit.Test;


public class CreateOrderWithoutIngredientsTest {
    private String accessToken;

    @Before
    public void setup() {
        RestAssured.baseURI = UserData.getBaseUrl();
    }

    @Test
    public void shouldRejectOrderWithoutIngredients() {
        // 1. Получаем токен через помощника
        accessToken = AuthHelper.getValidAccessToken(UserData.getBaseUrl());

        // 2. Формируем JSON с ПУСТЫМ списком ингредиентов
        String jsonBody = "{\"ingredients\": []}";

        // 3. Создаём заказ с авторизацией, но без ингредиентов
        Response orderResponse = RestAssured.given()
                .header("Authorization", "Bearer " + accessToken)
                .contentType(ContentType.JSON)
                .body(jsonBody)
                .when()
                .post("/api/orders")
                .then()
                .extract()
                .response();

        // 4. ПРОВЕРЯЕМ ОЖИДАЕМУЮ ОШИБКУ
        orderResponse.then()
                .statusCode(400); // Ожидаем Bad Request

    }
}
