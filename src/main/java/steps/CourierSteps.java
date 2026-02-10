package steps;

import courier.CourierLogin;
import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import courier.CourierModel;

import static io.restassured.RestAssured.given;

public class CourierSteps {

    @Step("Создание курьера")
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
    @Step("Логин курьера с логином: {login}")
    public static Response loginCourier(String login, String password) {
        CourierLogin loginData = new CourierLogin(login, password);
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(loginData) // убрала сериализацию и добавила конкатенацию
                .when()
                .post("/api/v1/courier/login");
    }
    @Step("Удаление курьера с ID: {id}")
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
}
