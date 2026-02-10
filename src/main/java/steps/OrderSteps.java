package steps;
import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import order.OrderCreate;

import static io.restassured.RestAssured.given;

// Шаги для заказа
public class OrderSteps {
    private static final String CREATE_ORDER_PATH = "/api/v1/orders";
    private static final String ORDERS_PATH = "/api/v1/orders";

    @Step("Создание заказа")
    public static Response createOrder(OrderCreate orderBody) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(orderBody)
                .when()
                .post(CREATE_ORDER_PATH)
                .then()
                .extract()
                .response();
    }
    // получение списка заказов
    @Step("Получение списка заказов")
    public static Response getOrderList() {
        return given()
                .log().all()
                .when()
                .get(ORDERS_PATH)
                .then()
                .extract()
                .response();
    }
    @Step("Получение информации о заказе по треку: {track}")
    public static io.restassured.response.Response cancelOrder(int track) {
        return io.restassured.RestAssured
                .given()
                .log().all()
                .when()
                .put("/api/v1/orders/cancel?track=" + track);
    }
}
