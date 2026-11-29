import io.qameta.allure.Step;
import io.restassured.RestAssured;
import org.example.Order;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;

public class CreationOrderTest {

    @BeforeEach
    void setUp() {
        RestAssured.baseURI = "https://qa-scooter.education-services.ru";
    }

    @ParameterizedTest
    @MethodSource("providerOrderTestData")
    @DisplayName("Создание заказа с разными вариантами цветов")
    @Step("Запросы на создание заказа с разными вариантами цветов")

    void createOrderWithDifferentColour(List<String> color) {

        Order order = new Order("Naruto", "Uchiha", "Konoha, 142 apt.", "4", "+7 800 355 35 35", 5, "2026-12-01", "Saske, come back to Konoha", color);
        given()
                .header("Content-Type", "application/json")
                .body(order)
                .when()
                .post("/api/v1/orders")
                .then()
                .statusCode(201)
                .assertThat().body("track", notNullValue());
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
