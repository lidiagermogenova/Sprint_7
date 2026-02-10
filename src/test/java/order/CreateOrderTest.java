package order;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.List;

import static data.TestData.*;
import static java.net.HttpURLConnection.*;
import static steps.OrderSteps.createOrder;
import static org.hamcrest.Matchers.notNullValue;


@RunWith(Parameterized.class)
public class CreateOrderTest extends OrderBaseTest {
    private final List<String> colors;

    public CreateOrderTest(List<String> colors) {
        this.colors = colors;
    }
    @Parameterized.Parameters(name = "colors={0}")
    public static Object[][] data() {
        return new Object[][] {
                {Arrays.asList("BLACK")},
                {Arrays.asList("GREY")},
                {Arrays.asList("BLACK", "GREY")},
                {null}
        };
    }

    @Test
    @DisplayName("Создание заказа")
    @Description("Тест проверяет возможность создания заказа с различными вариантами цветов самоката. " +
            "Ожидается успешное создание заказа и получение трек-номера. " +
            "Тестируются случаи: черный цвет, серый цвет, оба цвета, цвет не указан.")
    public void testCreateOrder() {
        OrderCreate order = new OrderCreate(
                getOrderFirstName(),
                getOrderLastName(),
                getOrderAddress(),
                getOrderMetroStation(),
                getOrderPhone(),
                getOrderRentTime(),
                getOrderDeliveryDate(),
                getOrderComment(),
                colors
        );

        this.track = createOrder(order)
                .then()
                .log().all()
                .statusCode(HTTP_CREATED)
                .body("track", notNullValue())
                .extract()
                .path("track");
    }
}