package steps;

import config.ApiConfig;
import endpoints.Endpoints;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.example.Courier;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class LoginSteps {

    @Step("Логин курьера и получение его Id")

    public int loginCourierAndGetId(Courier courier) {

        Response response = given()
                .header("Content-Type", ApiConfig.HEADER_CONTENT_TYPE)
                .body(courier)
                .when()
                .post(Endpoints.LOGIN_COURIER);
        response.then().statusCode(200)
                .assertThat().body("id", notNullValue());

        return response.path("id");
    }

    @Step("Отправка запроса на логин курьера")

    public Response loginCourierSuccess(Map<String, String> courierData) {

        return given()
                .header("Content-Type", ApiConfig.HEADER_CONTENT_TYPE)
                .body(courierData)
                .when()
                .post(Endpoints.LOGIN_COURIER);
    }

    @Step("Проверка наличия id в ответе на запрос логина")

    public void checkCourierIdAfterLogin(Response response) {
        response.then()
                .assertThat().body("id", notNullValue());
    }

    @Step("Отправка запроса на логин курьера с неполными данными")

    public Response sendLoginCourierRequestWithoutParam(Map<String, String> courierData) {

        return given()
                .header("Content-Type", ApiConfig.HEADER_CONTENT_TYPE)
                .body(courierData)
                .when()
                .post(Endpoints.LOGIN_COURIER);
    }

    @Step("Проверка неуспешного ответа после логина с неполными данными")

    public void checkResponseAfterLoginFailed(Response response) {
        response.then()
                .assertThat().body("message", equalTo("Недостаточно данных для входа"));
    }

    @Step("Проверка неуспешного ответа после логина с неправильными логином и паролем")

    public void checkResponseAfterLoginFailedWithWrongData(Response response) {
        response.then()
                .assertThat().body("message", equalTo("Учетная запись не найдена"));
    }
}
