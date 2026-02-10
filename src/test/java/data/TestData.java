package data;

import com.github.javafaker.Faker;
import io.qameta.allure.Step;

// все константы и все генерируемые данные храним здесь

public class TestData {
    public static final String BASE_URI = "https://qa-scooter.praktikum-services.ru";
    // генерация логина через библиотеку Faker
    static Faker user = new Faker();

    @Step("Генерация тестового логина")
    public static String getLogin() {
        return user.name().lastName() + System.currentTimeMillis();
    }
    @Step("Генерация тестового пароля")
    public static String getPassword() {
     return user.regexify("[0-9]{4}");
    }
    @Step("Генерация тестового имени")
    public static String getFirstName() {
     return user.name().firstName();
    }
    @Step("Генерация имени для заказа")
    public static String getOrderFirstName() {
        return user.name().firstName();
    }
    @Step("Генерация фамилии для заказа")
    public static String getOrderLastName() {
        return user.name().lastName();
    }
    @Step("Генерация адреса для заказа")
    public static String getOrderAddress() {
        return user.address().streetAddress();
    }
    @Step("Получение станции метро для заказа")
    public static String getOrderMetroStation() {
        return "4";
    }
    @Step("Генерация номера телефона для заказа")
    public static String getOrderPhone() {
        return "+7" + user.number().digits(10);
    }
    @Step("Получение времени аренды для заказа")
    public static int getOrderRentTime() {
        return 5;
    }
    @Step("Получение даты доставки для заказа")
    public static String getOrderDeliveryDate() {
        return "2026-01-30";
    }
    @Step("Получение комментария для заказа")
    public static String getOrderComment() {
        return "Test comment";
    }
}
