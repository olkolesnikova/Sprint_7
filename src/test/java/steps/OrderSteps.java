package steps;

import config.ApiConfig;
import endpoints.Endpoints;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.example.Order;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.instanceOf;
import static org.hamcrest.Matchers.notNullValue;

public class OrderSteps {

    @Step("Отправка запроса на создание заказа")

    public Response sendCreateOrderRequest(Order order) {

        return given()
                .header("Content-Type", ApiConfig.HEADER_CONTENT_TYPE)
                .body(order)
                .when()
                .post(Endpoints.CREATE_ORDER);
    }

    @Step("Проверка тела ответа - есть track")

    public void checkResponseBodyFromOrder(Response response) {

        response.then()
                .assertThat().body("track", notNullValue());
    }

    @Step("Отправка запроса на получение списка заказов без Id")

    public Response sendGetOrderListRequest() {

        return given()
                .header("Content-Type", ApiConfig.HEADER_CONTENT_TYPE)
                .when()
                .get(Endpoints.GET_ORDER);
    }

    @Step("Проверка тела ответа - есть поле orders")

    public void checkResponseBodyFromOrderListRequest(Response response) {

        response.then()
                .assertThat().body("orders", notNullValue())
                .assertThat().body("orders", instanceOf(List.class));
    }

    @Step("Отправка запроса на получение списка заказов c Id")

    public Response sendGetOrderListRequestWithId(int courierId) {

        return given()
                .header("Content-Type", ApiConfig.HEADER_CONTENT_TYPE)
                .queryParam("courierId", courierId)
                .when()
                .get(Endpoints.GET_ORDER);
    }

}

