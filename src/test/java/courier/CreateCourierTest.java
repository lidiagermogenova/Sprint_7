package courier;

import data.BaseApiTest;
import org.junit.Test;

import static data.TestData.*;
import static java.net.HttpURLConnection.*;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import static steps.CourierSteps.createCourier;

public class CreateCourierTest extends BaseApiTest {
    // Тест: успешное создание курьера
    @Test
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
    // Тест: нельзя создать двух одинаковых курьеров
    @Test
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
    //Тест: Нельзя создать курьера БЕЗ логина
    @Test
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
    //Тест: нельзя создать курьера БЕЗ пароля
    @Test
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
