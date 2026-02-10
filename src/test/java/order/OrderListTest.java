package order;

import data.BaseApiTest;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.Test;

import static java.net.HttpURLConnection.HTTP_OK;
import static org.hamcrest.Matchers.notNullValue;
import static steps.OrderSteps.getOrderList;

import static org.hamcrest.Matchers.greaterThanOrEqualTo;

@DisplayName("Тестирование получения списка заказов")
public class OrderListTest extends BaseApiTest {

    @Test
    @DisplayName("Получение списка всех заказов")
    @Description("Тест проверяет возможность получения списка всех заказов в системе. " +
            "Ожидается успешный ответ с кодом 200, содержание в формате JSON, " +
            "наличие поля 'orders' в ответе и что список заказов может быть пустым или содержать элементы.")
    public void testGetOrdersList() {
        Response response = getOrderList();

        response.then()
                .assertThat()
                .statusCode(HTTP_OK)
                .contentType("application/json")
                .body("orders", notNullValue())
                .body("orders.size()", greaterThanOrEqualTo(0));
    }
}
