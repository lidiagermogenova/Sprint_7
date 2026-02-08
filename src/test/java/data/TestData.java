package data;

import com.github.javafaker.Faker;

// все константы и все генерируемые данные храним здесь

public class TestData {
    public static final String BASE_URI = "https://qa-scooter.praktikum-services.ru";
    // генерация логина через библиотеку Faker
    static Faker user = new Faker();

    // для успешного создания курьера
    public static String getLogin() {
        return user.name().lastName() + System.currentTimeMillis();
    }
    // регулярное выражение, которое помогает нам генерировать пароль определённой длины и из чисел 0-9
    public static String getPassword() {
     return user.regexify("[0-9]{4}");
    }
    public static String getFirstName() {
     return user.name().firstName();
    }
    // для создания заказа
    public static String getOrderFirstName() {
        return user.name().firstName();
    }
    public static String getOrderLastName() {
        return user.name().lastName();
    }
    public static String getOrderAddress() {
        return user.address().streetAddress();
    }
    public static String getOrderMetroStation() {
        return "4";
    }
    public static String getOrderPhone() {
        return "+7" + user.number().digits(10);
    }
    public static int getOrderRentTime() {
        return 5;
    }
    public static String getOrderDeliveryDate() {
        return "2026-01-30";
    }
    public static String getOrderComment() {
        return "Test comment";
    }
}
