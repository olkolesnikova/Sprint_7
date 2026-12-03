package base;

import config.ApiConfig;
import config.TestData;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import org.example.Courier;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import steps.CourierSteps;
import steps.LoginSteps;
import steps.OrderSteps;

import java.util.UUID;

public class BaseTest {

    protected int courierId;
    protected Courier courier;

    protected CourierSteps courierSteps;
    protected LoginSteps loginSteps;
    protected OrderSteps orderSteps;

    @BeforeEach
    public void setUp() {

        RestAssured.baseURI = ApiConfig.BASE_URL;
        RestAssured.filters(new AllureRestAssured());

        courierSteps = new CourierSteps();
        loginSteps = new LoginSteps();
        orderSteps = new OrderSteps();

        courierId = 0;
        courier = new Courier("Alexander_" + UUID.randomUUID().toString().substring(0, 8), TestData.PASSWORD, TestData.FIRST_NAME_FOR_CREATION);

    }

    @AfterEach
    public void tearDown() {

        if (courierId != 0) {
            courierSteps.deleteCourier(courierId);
        }
    }
}
