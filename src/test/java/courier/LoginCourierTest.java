package courier;

import io.restassured.response.Response;
import org.junit.Assume;
import org.junit.Test;

import static java.net.HttpURLConnection.*;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;
import static steps.CourierSteps.loginCourier;

public class LoginCourierTest extends CourierBaseTest {

    // Тест: возможность войти под существующим логином
    @Test
    public void testCourierCanLogin() {
        loginCourier(login, password)
                .then()
                .log().all()
                .statusCode(HTTP_OK)
                .body("id", notNullValue());
    }
    // Тест: невозможно зайти БЕЗ логина
    @Test
    public void testRequirementLoginField() {
        loginCourier(null, password)
                .then()
                .log().all()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Учетная запись не найдена"));
    }
    //Тест: невозможно зайти БЕЗ пароля
    @Test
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
    public void testWithNonexistentLogin() {
        loginCourier("non-existent" + login, password)
                .then()
                .log().all()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Учетная запись не найдена"));
    }
    //Тест: вход с неправильным паролем
    @Test
    public void testErrorIfLoginOrPasswordIncorrect() {
        loginCourier(login, "wrong password")
                .then()
                .log().all()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Учетная запись не найдена"));
    }
}
