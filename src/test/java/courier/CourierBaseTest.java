package courier;

import data.BaseApiTest;
import data.TestData;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;

import static java.net.HttpURLConnection.HTTP_CREATED;
import static java.net.HttpURLConnection.HTTP_OK;
import static org.hamcrest.Matchers.notNullValue;
import static steps.CourierSteps.createCourier;
import static steps.CourierSteps.deleteCourier;
import static steps.CourierSteps.loginCourier;

public class CourierBaseTest extends BaseApiTest {
    protected String login;
    protected String password;
    protected String firstName;

    @Before //перед каждым тестом новые данные
    public void setUpCourierData() {
        login = TestData.getLogin();
        password = TestData.getPassword();
        firstName = TestData.getFirstName();

        CourierModel courier = new CourierModel(login, password, firstName);
        createCourier(courier)
                .then()
                .statusCode(HTTP_CREATED);
    }

    @After //после каждого теста удаляет курьера
    public void cleanUpCourier() {
        try {
            Response response = loginCourier(login, password);
            if (response.statusCode() != HTTP_OK) return;

            String id = response.then()
                    .body("id", notNullValue())
                    .extract()
                    .path("id");
            deleteCourier(id);
        } catch (Exception e) {}
    }
}
