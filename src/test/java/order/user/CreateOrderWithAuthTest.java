package order.user;
import burgerstella.api.AuthHelper;
import burgerstella.api.OrderData;
import burgerstella.api.UserData;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import java.util.List;
import java.util.stream.Collectors;

public class CreateOrderWithAuthTest {
    private String accessToken;
    private String createdOrderId;
    private List<String> ingredientIds;

    @Before
    public void setup() {
        RestAssured.baseURI = UserData.getBaseUrl();
    }

    @Test
    public void shouldSuccessfullyCreateOrderWithAuth() {

        accessToken = AuthHelper.getValidAccessToken(UserData.getBaseUrl());


        ingredientIds = OrderData.getStandardBurgerIngredients();

        if (ingredientIds.isEmpty()) {
            throw new RuntimeException("Список ингредиентов в OrderData пуст!");
        }


        String ingredientsJsonArray = ingredientIds.stream()
                .map(id -> "\"" + id + "\"")
                .collect(Collectors.joining(", ", "[", "]"));

        String jsonBody = "{\"ingredients\": " + ingredientsJsonArray + "}";


        Response orderResponse = RestAssured.given()
                .header("Authorization", "Bearer " + accessToken)
                .contentType(ContentType.JSON)
                .body(jsonBody)
                .when()
                .post("/api/orders")
                .then()
                .extract()
                .response();
        orderResponse.then()
                .statusCode(200);
    }

    @After
    public void tearDown() {
        if (createdOrderId != null && accessToken != null) {
            try {
                RestAssured.given()
                        .header("Authorization", "Bearer " + accessToken)
                        .when()
                        .delete("/api/orders/" + createdOrderId);
            } catch (Exception e) {

            }
            createdOrderId = null;
        }
    }
}
