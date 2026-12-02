import base.BaseTest;
import config.TestData;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;



public class CreationCourierTest extends BaseTest {

    @Test
    @DisplayName("Успешное создание курьера")

    void createCourierSuccess() {

        Response response = sendCreateCourierRequest();
        checkStatusCode(response, 201);
        checkResponseBodyAfterCreation(response);
        loginCourierAndGetId();
    }

    @Test
    @DisplayName("Создание курьера с существующим логином")

    void createCourierWithExistLogin() {

        Response response = sendCreateCourierRequest();
        checkStatusCode(response, 201);
        checkResponseBodyAfterCreation(response);
        loginCourierAndGetId();

        Response responseForExistCourier = sendCreateCourierRequest();
        checkStatusCode(responseForExistCourier, 409);
        checkResponseBodyForExistCourier(responseForExistCourier);
    }

    @Test
    @DisplayName("Создание курьера без логина")

    void createCourierWithoutLogin() {

        Map<String, String> queryWithoutLogin = new HashMap<>();
        queryWithoutLogin.put("password", TestData.PASSWORD);
        queryWithoutLogin.put("firstName", TestData.FIRST_NAME);
        Response response = sendCreateCourierRequestWithoutParam(queryWithoutLogin);
        checkStatusCode(response, 400);
        checkResponseBodyWithError(response);
    }

    @Test
    @DisplayName("Создание курьера без пароля")

    void createCourierWithoutPassword() {

        Map<String, String> queryWithoutPassword = new HashMap<>();
        queryWithoutPassword.put("login", TestData.LOGIN);
        queryWithoutPassword.put("firstName", TestData.FIRST_NAME);
        Response response = sendCreateCourierRequestWithoutParam(queryWithoutPassword);
        checkStatusCode(response, 400);
        checkResponseBodyWithError(response);
    }
}
