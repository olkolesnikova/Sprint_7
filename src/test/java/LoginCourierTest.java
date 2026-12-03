import base.BaseTest;
import config.TestData;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

public class LoginCourierTest extends BaseTest {

    @Test
    @DisplayName("Успешный логин курьера")
    void loginCourierSuccess() {

        Response response = courierSteps.sendCreateCourierRequest(courier);
        courierSteps.checkStatusCode(response, 201);
        courierSteps.checkResponseBodyAfterCreation(response);

        Map<String, String> bodyForLogin = new HashMap<>();
        bodyForLogin.put("login", courier.getLogin());
        bodyForLogin.put("password", courier.getPassword());

        Response responseAfterLogin = loginSteps.loginCourierSuccess(bodyForLogin);
        courierSteps.checkStatusCode(responseAfterLogin, 200);
        loginSteps.checkCourierIdAfterLogin(responseAfterLogin);

        courierId = responseAfterLogin
                .then()
                .extract().path("id");
    }

    @Test
    @DisplayName("Неуспешный логин курьера без логина")
    void loginCourierWithoutLogin() {

        Map<String, String> bodyForLogin = new HashMap<>();
        bodyForLogin.put("password", TestData.PASSWORD);

        Response response = loginSteps.sendLoginCourierRequestWithoutParam(bodyForLogin);
        courierSteps.checkStatusCode(response, 400);
        loginSteps.checkResponseAfterLoginFailed(response);

    }

    @Test
    @DisplayName("Неуспешный логин курьера без пароля")
    void loginCourierWithoutPassword() {

        Map<String, String> bodyForLogin = new HashMap<>();
        bodyForLogin.put("login", TestData.LOGIN);

        Response response = loginSteps.sendLoginCourierRequestWithoutParam(bodyForLogin);
        courierSteps.checkStatusCode(response, 400);
        loginSteps.checkResponseAfterLoginFailed(response);
    }

    @Test
    @DisplayName("Логин с неправильными данными")
    void loginWithWrongLogin() {
        Map<String, String> bodyForLogin = new HashMap<>();
        bodyForLogin.put("login", TestData.WRONG_LOGIN);
        bodyForLogin.put("password", TestData.PASSWORD);

        Response response = loginSteps.sendLoginCourierRequestWithoutParam(bodyForLogin);
        courierSteps.checkStatusCode(response, 404);
        loginSteps.checkResponseAfterLoginFailedWithWrongData(response);
    }

    @Test
    @DisplayName("Логин с неправильным паролем")
    void loginWithWrongPassword() {

        Response response = courierSteps.sendCreateCourierRequest(courier);
        courierSteps.checkStatusCode(response, 201);
        courierSteps.checkResponseBodyAfterCreation(response);
        loginSteps.loginCourierAndGetId(courier);

        Map<String, String> body = new HashMap<>();
        body.put("login", courier.getLogin());
        body.put("password", TestData.WRONG_PASSWORD);

        Response responseAfterLogin = loginSteps.sendLoginCourierRequestWithoutParam(body);
        courierSteps.checkStatusCode(responseAfterLogin, 404);
        loginSteps.checkResponseAfterLoginFailedWithWrongData(responseAfterLogin);
    }

}
