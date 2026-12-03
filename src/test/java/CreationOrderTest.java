import base.BaseTest;
import config.TestData;
import io.restassured.response.Response;
import org.example.Order;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

public class CreationOrderTest extends BaseTest {

    @ParameterizedTest
    @MethodSource("providerOrderTestData")
    @DisplayName("Создание заказа с разными вариантами цветов")

    void createOrderWithDifferentColour(List<String> color) {

        Order order = new Order(TestData.FIRST_NAME_FOR_ORDER, TestData.LAST_NAME_FOR_ORDER,
                TestData.ADDRESS_FOR_ORDER, TestData.METRO_STATION_FOR_ORDER,
                TestData.PHONE_FOR_ORDER, TestData.RENT_TIME_FOR_ORDER,
                TestData.getDeliveryDate(), TestData.COMMENT_FOR_ORDER, color);

        Response response = orderSteps.sendCreateOrderRequest(order);
        courierSteps.checkStatusCode(response, 201);
        orderSteps.checkResponseBodyFromOrder(response);
    }

    private static Stream<Arguments> providerOrderTestData() {
        return Stream.of(
                Arguments.of(List.of("BLACK")),
                Arguments.of(List.of("GREY")),
                Arguments.of(List.of("BLACK", "GREY")),
                Arguments.of(List.of())
        );
    }
}
