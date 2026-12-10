package order.user;

import burgerstella.api.OrderData;
import burgerstella.api.UserData;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.Before;
import org.junit.Test;
import static org.hamcrest.Matchers.*;

import java.util.List;
import java.util.stream.Collectors;

public class CreateOrderWithoutAuthTest {

    @Before
    public void setup() {

        RestAssured.baseURI = UserData.getBaseUrl();
    }

    @Test
    public void shouldSuccessfullyCreateOrderWithoutAuth() {
        // 1. Получаем ингредиенты из OrderData
        List<String> ingredientIds = OrderData.getStandardBurgerIngredients();

        if (ingredientIds.isEmpty()) {
            throw new RuntimeException("Список ингредиентов в OrderData пуст!");
        }


        String ingredientsJsonArray = ingredientIds.stream()
                .map(id -> "\"" + id + "\"")
                .collect(Collectors.joining(", ", "[", "]"));

        String jsonBody = "{\"ingredients\": " + ingredientsJsonArray + "}";

        // 3. ОТПРАВКА ЗАПРОСА (только здесь используется .body(String))
        Response orderResponse = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(jsonBody)  // <--- ТОЛЬКО строка JSON, никаких проверок здесь!
                .when()
                .post("/api/orders")
                .then()
                .extract()
                .response();

        // 4. ПРОВЕРКА ОТВЕТА (здесь используются .body("field", is(value)))
        orderResponse.then()
                .statusCode(200)
                .body("success", is(true))
                .body("name", notNullValue())
                .body("order.number", notNullValue());
    }
}