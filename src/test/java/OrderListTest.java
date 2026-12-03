import base.BaseTest;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

public class OrderListTest extends BaseTest {

    @Test
    @DisplayName("Получение списка заказов без id курьера")

    void getOrderList() {

        Response response = orderSteps.sendGetOrderListRequest();
        courierSteps.checkStatusCode(response, 200);
        orderSteps.checkResponseBodyFromOrderListRequest(response);

    }

    @Test
    @DisplayName("Получение списка заказов с courierId")

    void getOrderListWithCourierId() {

        Response response = courierSteps.sendCreateCourierRequest(courier);
        courierSteps.checkStatusCode(response, 201);
        courierSteps.checkResponseBodyAfterCreation(response);
        courierId = loginSteps.loginCourierAndGetId(courier);

        Map<String, String> bodyForLogin = new HashMap<>();
        bodyForLogin.put("login", courier.getLogin());
        bodyForLogin.put("password", courier.getPassword());


        Response responseAfterLogin = loginSteps.loginCourierSuccess(bodyForLogin);
        courierSteps.checkStatusCode(responseAfterLogin, 200);
        loginSteps.checkCourierIdAfterLogin(responseAfterLogin);

        courierId = responseAfterLogin
                .then()
                .extract().path("id");

        Response responseOrderList = orderSteps.sendGetOrderListRequestWithId(courierId);
        courierSteps.checkStatusCode(responseOrderList, 200);
        orderSteps.checkResponseBodyFromOrderListRequest(responseOrderList);

    }

}

