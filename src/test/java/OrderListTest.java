import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.example.Courier;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class OrderListTest {

    private int courierId;

    @BeforeEach
    public void setUp() {

        RestAssured.baseURI = "https://qa-scooter.education-services.ru";

    }

    @AfterEach
    @Step("Запрос на удаление созданного курьера")
    public void tearDown() {

        if (courierId != 0) {
            HashMap<String, String> queryForDeletion = new HashMap<>();
            queryForDeletion.put("id", String.valueOf(courierId));

            given()
                    .header("Content-Type", "application/json")
                    .body(queryForDeletion)
                    .when()
                    .delete("/api/v1/courier/" + courierId)
                    .then().statusCode(200);
        }
    }

    @Test
    @DisplayName("Получение списка заказов без id курьера")
    @Step("Запрос на получение списка заказов")
    void getOrderList() {

        given()
                .header("Content-Type", "application/json")
                .when()
                .get("/api/v1/orders")
                .then()
                .statusCode(200)
                .assertThat().body("orders", notNullValue())
                .assertThat().body("orders", instanceOf(List.class));

    }

    @Test
    @DisplayName("Получение списка заказов с courierId")
    @Step("Запрос на получение списка заказов с предварительным созданием курьера и его логином для получения id")
    void getOrderListWithCourierId() {

        Courier courier = new Courier("Alexander_" + UUID.randomUUID().toString().substring(0, 8), "12345", "Alex");


        given()
                .header("Content-Type", "application/json")
                .body(courier)
                .when()
                .post("/api/v1/courier")
                .then()
                .assertThat().body("ok", equalTo(true))
                .statusCode(201);

        Map<String, String> bodyForLogin = new HashMap<>();
        bodyForLogin.put("login", courier.getLogin());
        bodyForLogin.put("password", courier.getPassword());


        Response responseAfterLogin =
                given()
                        .header("Content-Type", "application/json")
                        .body(bodyForLogin)
                        .when()
                        .post("/api/v1/courier/login");

        responseAfterLogin.then()
                .assertThat().body("id", notNullValue())
                .statusCode(200);

        courierId = responseAfterLogin
                .then()
                .extract().path("id");


        given()
                .header("Content-Type", "application/json")
                .queryParam("courierId", courierId)
                .when()
                .get("/api/v1/orders")
                .then()
                .assertThat().body("orders", notNullValue())
                .statusCode(200);
    }

}

