package steps;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import courier.CourierModel;

import static io.restassured.RestAssured.given;

public class CourierSteps {

    public static Response createCourier(CourierModel courierModel) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(courierModel)
                .when()
                .post("/api/v1/courier")
                .then()
                .extract().response();
    }
    //метод логина курьера
    public static Response loginCourier(String login, String password) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body("{\"login\": \"" + login + "\", \"password\": \"" + password + "\"}")
                .when()
                .post("/api/v1/courier/login");
    }
    // метод удаления курьера
    public static Response deleteCourier(String courierId) {
        return given()
                .log().all()
                .when()
                .delete("/api/v1/courier/" + courierId);
    }
    //метод для получения АйДи курьера
    public static String getCourierId(String login, String password) {
        return loginCourier(login, password)
                .then()
                .extract()
                .path("id")
                .toString();
    }

    // СЮДА ДОБАВИТЬ ПОЛУЧЕНИЕ СПИСКА ЗАКАЗОВ ДЛЯ OrderListTest???
}
