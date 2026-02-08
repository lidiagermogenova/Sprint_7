package order;

import data.BaseApiTest;
import io.restassured.response.Response;
import org.junit.Test;

import static java.net.HttpURLConnection.HTTP_OK;
import static org.hamcrest.Matchers.notNullValue;
import static steps.OrderSteps.getOrderList;

import static org.hamcrest.Matchers.greaterThanOrEqualTo;

public class OrderListTest extends BaseApiTest {

    @Test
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
