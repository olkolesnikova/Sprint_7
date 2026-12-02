package base;

import config.ApiConfig;
import endpoints.Endpoints;
import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.example.Courier;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import io.qameta.allure.restassured.AllureRestAssured;

public class BaseTest {

    protected int courierId;
    protected Courier courier;

    @BeforeEach
    public void setUp() {

        RestAssured.baseURI = ApiConfig.BASE_URL;
        RestAssured.filters(new AllureRestAssured());
        courierId = 0;
        courier = new Courier("Alexander_" + UUID.randomUUID().toString().substring(0, 8), "12345", "Alex");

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

    @AfterEach
    public void tearDown() {

        if (courierId != 0) {
            deleteCourier(courierId);
        }
    }

    @Step("Отправка запроса на создание курьера")
    public Response sendCreateCourierRequest() {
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

    @Step("Логин курьера и получение его Id")

    public void loginCourierAndGetId() {

        Response response = given()

                .header("Content-Type", ApiConfig.HEADER_CONTENT_TYPE)
                .body(courier)
                .when()
                .post(Endpoints.LOGIN_COURIER);
        response.then().statusCode(200)
                .assertThat().body("id", notNullValue());

        courierId = response.path("id");
        System.out.println("courierId: " + courierId);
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
}
