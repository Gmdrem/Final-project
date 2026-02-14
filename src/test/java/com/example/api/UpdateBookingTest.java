package com.example.api; //Пакет для API-тестов

import io.restassured.http.ContentType; //Enum RestAssured с типами контента
import org.junit.jupiter.api.Test; //Аннотация JUnit 5
import io.qameta.allure.*; //Аннотации Allure
import static io.restassured.RestAssured.*; //Static import методов RestAssured
import static org.hamcrest.Matchers.*; //Используются в .body() для проверок ответа

//Автотест обновления бронирования
public class UpdateBookingTest extends BaseTest {

    @Test
    @Story("Successful booking update")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Обновление существующего бронирования с корректными данными")
    void updateBookingSuccessfully() {
        int bookingId = 2; // ID существующего бронирования

        String requestBody = """
            {
                "firstname" : "Jane",
                "lastname" : "Doe",
                "totalprice" : 200,
                "depositpaid" : false,
                "bookingdates" : {
                    "checkin" : "2026-02-01",
                    "checkout" : "2026-02-05"
                },
                "additionalneeds" : "Late Checkout"
            }
        """; //JSON сообщение, как в Swagger. Данные, которые отправляем на сервер, чтобы их там обновить

        given()
                .log().all() // Логируем запрос
                .contentType(ContentType.JSON) //Отправка json на сервер
                .cookie("token", authToken) //Авторизация передаётся через cookie
                .body(requestBody) // Тело запроса
                .when() //Когда шлю тело
                .put("/booking/" + bookingId) //Метод PUT-запрос на /booking
                .then() //Сделал запрос и ожидаю ответ
                .log().all() // Логируем ответ
                .statusCode(200) //Тогда успешная отправка 200 код (проверка на ok)
                .body("firstname", equalTo("Jane"))
                .body("lastname", equalTo("Doe"))
                .body("totalprice", equalTo(200))
                .body("depositpaid", equalTo(false))
                .body("bookingdates.checkin", equalTo("2026-02-01"))
                .body("bookingdates.checkout", equalTo("2026-02-05"))
                .body("additionalneeds", equalTo("Late Checkout"));
    } //Тест проверяет, что существующее бронирование можно успешно обновить через PUT-запрос с авторизацией,
    // и сервер возвращает обновлённые данные
}
