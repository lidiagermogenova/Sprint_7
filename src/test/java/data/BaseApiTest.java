package data;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import org.junit.BeforeClass;

import static data.TestData.BASE_URI;

// Настройка baseURI для всех тестов
public class BaseApiTest {

    @BeforeClass
    public static void setUp() {
        RestAssured.baseURI = BASE_URI; // базовый УРЛ проекта

        RestAssured.filters(new AllureRestAssured()); //Аллюр автоматически прикрепляет запрос и отве
    }
}
