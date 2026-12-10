package order.user;

import burgerstella.api.AuthHelper;
import burgerstella.api.UserData;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.apache.http.HttpStatus;
import org.junit.Before;
import org.junit.Test;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CreateOrderWithInvalidIngredientTest {
    private String accessToken;

    @Before
    public void setup() {
        RestAssured.baseURI = UserData.getBaseUrl();
    }

    @Test
    public void shouldRejectOrderWithInvalidIngredientHash() {

        accessToken = AuthHelper.getValidAccessToken(UserData.getBaseUrl());

        String invalidIngredientId = "000000000000000000000000";
        List<String> ingredients = List.of(invalidIngredientId);


        Map<String, List<String>> requestBody = new HashMap<>();
        requestBody.put("ingredients", ingredients);


        Response orderResponse = RestAssured.given()
                .header("Authorization", "Bearer " + accessToken)
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/api/orders")
                .then()
                .extract()
                .response();


        orderResponse.then()
                .statusCode(HttpStatus.SC_BAD_REQUEST);
    }
}