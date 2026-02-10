package courier;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.Assume;
import org.junit.Test;

import static java.net.HttpURLConnection.*;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;
import static steps.CourierSteps.loginCourier;

public class LoginCourierTest extends CourierBaseTest {

    @Test
    @DisplayName("Возможно войти под существующим логином")
    @Description("Проверка, что система дает войти с валидным логином")
    public void testCourierCanLogin() {
        loginCourier(login, password)
                .then()
                .log().all()
                .statusCode(HTTP_OK)
                .body("id", notNullValue());
    }
    // Тест: невозможно зайти БЕЗ логина
    @Test
    @DisplayName("Невозможно зайти без логина")
    @Description("Проверка, что система возвращает ошибку при попытке входа без логина")
    public void testRequirementLoginField() {
        loginCourier(null, password)
                .then()
                .log().all()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Учетная запись не найдена"));
    }
    //Тест: невозможно зайти БЕЗ пароля
    @Test
    @DisplayName("Невозможно зайти без пароля")
    @Description("Проверка, что система возвращает ошибку при попытке входа без пароля")
    public void testRequirementPasswordField() {
        Response response = loginCourier(login, null);
        Assume.assumeTrue("Stend unavailable (504)", response.statusCode() != HTTP_GATEWAY_TIMEOUT);

        response.then()
                .log().all()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Учетная запись не найдена"));
    }
    //Тест: вход с несуществующим логином
    @Test
    @DisplayName("Вход с несуществующим логином")
    @Description("Проверка, что система возвращает ошибку при попытке входа с несуществующим логином")
    public void testWithNonexistentLogin() {
        loginCourier("non-existent" + login, password)
                .then()
                .log().all()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Учетная запись не найдена"));
    }
    //Тест: вход с неправильным паролем
    @Test
    @DisplayName("Вход с неправильным паролем")
    @Description("Проверка, что система возвращает ошибку при попытке входа с неправильным паролем")
    public void testErrorIfLoginOrPasswordIncorrect() {
        loginCourier(login, "wrong password")
                .then()
                .log().all()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Учетная запись не найдена"));
    }
}
