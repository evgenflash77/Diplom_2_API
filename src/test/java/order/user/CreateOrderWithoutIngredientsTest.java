package order.user;
import burgerstella.api.AuthHelper;
import burgerstella.api.UserData;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.apache.http.HttpStatus;
import org.junit.Before;
import org.junit.Test;
import io.qameta.allure.Description;

public class CreateOrderWithoutIngredientsTest {
    private String accessToken;

    @Before
    public void setup() {
        RestAssured.baseURI = UserData.getBaseUrl();
    }

    @Test
    @DisplayName("Заказ без ингредиентов должен быть отклонён")
    @Description("Тест проверяет, что API отклоняет создание заказа без ингредиентов. Ожидается статус 400 Bad Request.")
    public void shouldRejectOrderWithoutIngredients() {

        accessToken = AuthHelper.getValidAccessToken(UserData.getBaseUrl());


        String jsonBody = "{\"ingredients\": []}";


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
                .statusCode(HttpStatus.SC_BAD_REQUEST); // Ожидаем Bad Request
    }
}