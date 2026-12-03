package steps;

import config.ApiConfig;
import endpoints.Endpoints;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.example.Courier;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class CourierSteps {

    @Step("Отправка запроса на создание курьера")
    public Response sendCreateCourierRequest(Courier courier) {

        return given()
                .header("Content-Type", ApiConfig.HEADER_CONTENT_TYPE)
                .body(courier)
                .when()
                .post(Endpoints.CREATE_COURIER);
    }

    @Step("Проверка статус-кода ответа: {expectedCode}")

    public void checkStatusCode(Response response, int expectedCode) {
        response.then()
                .statusCode(expectedCode);
    }

    @Step("Проверка тела ответа - есть ок")

    public void checkResponseBodyAfterCreation(Response response) {

        response.then()
                .assertThat().body("ok", equalTo(true));
    }

    @Step("Проверка тела ответа на запрос с существующим логином")

    public void checkResponseBodyForExistCourier(Response response) {
        response.then()
                .assertThat().body("message", equalTo("Этот логин уже используется. Попробуйте другой."));
    }

    @Step("Отправка запроса на создание курьера без обязательного параметра")

    public Response sendCreateCourierRequestWithoutParam(Map<String, String> courierData) {

        return given()
                .header("Content-Type", ApiConfig.HEADER_CONTENT_TYPE)
                .body(courierData)
                .when()
                .post(Endpoints.CREATE_COURIER);
    }

    @Step("Проверка тела ответа с ошибкой при создании курьера")

    public void checkResponseBodyWithError(Response response) {

        response.then()
                .assertThat().body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Step("Удаление созданного курьера с id {courierId}")
    public void deleteCourier(int courierId) {

        HashMap<String, String> queryForDeletion = new HashMap<>();
        queryForDeletion.put("id", String.valueOf(courierId));

        given()
                .header("Content-Type", ApiConfig.HEADER_CONTENT_TYPE)
                .body(queryForDeletion)
                .when()
                .delete(Endpoints.DELETE_COURIER + courierId)
                .then().statusCode(200);

    }
}
