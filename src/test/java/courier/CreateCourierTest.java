package courier;

import data.BaseApiTest;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;

import static data.TestData.*;
import static java.net.HttpURLConnection.*;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import static steps.CourierSteps.createCourier;

public class CreateCourierTest extends BaseApiTest {
    @Test
    @DisplayName("Успешное создание курьера")
    @Description("Проверка, что курьер создаётся с валидными данными")
    public void testCreateCourierSuccess() {
        CourierModel courier = new CourierModel(
                getLogin(),
                getPassword(),
                getFirstName()
        );

       createCourier(courier)
                .then()
                .statusCode(HTTP_CREATED)
                .body("ok", equalTo(true));
    }
    // Добавила аннотации
    @Test
    @DisplayName("Нельзя создать двух одинаковых курьеров")
    @Description("Проверка, что система не дает создать курьера с уже существующим логином")
    public void testCantHaveTwoIdenticalCourier() {

        CourierModel courier = new CourierModel(
                getLogin(),
                getPassword(),
                getFirstName()
        );

        //Создаем первый раз курьера
        createCourier(courier)
                .then()
                .log().all()
                .statusCode(HTTP_CREATED)
                .body("ok", equalTo(true));

        //Создаем второй раз такого же курьера
        createCourier(courier)
                .then()
                .log().all()
                .statusCode(HTTP_CONFLICT)
                .body("message", containsString("Этот логин уже используется"));
    }
    @Test
    @DisplayName("Нельзя создать курьера без логина")
    @Description("Проверка, что система возвращает ошибку при попытке создать курьера без логина")
    public void testCantCreateCourierWithoutLogin() {
        CourierModel courier = new CourierModel(
                null,
                getPassword(),
                getFirstName()
        );
        createCourier(courier)
                .then()
                .log().all()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }
    @Test
    @DisplayName("Нельзя создать курьера без пароля")
    @Description("Проверка, что система возвращает ошибку при попытке создать курьера без пароля")
    public void testCantCreateCourierWithoutPassword() {
        CourierModel courier = new CourierModel(
                getLogin(),
                null,
                getFirstName()
        );
        createCourier(courier)
                .then()
                .log().all()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }
}
