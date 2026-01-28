package com.example.api;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;
import io.qameta.allure.*;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class CreateBookingTest extends BaseTest { // Класс наследуется от BaseTest

    @Test
    @Story("Positive booking creation")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Создание бронирования с корректными данными")
    void createBookingSuccessfully() {
        String requestBody = """
            {
                "firstname" : "John",
                "lastname" : "Doe",
                "totalprice" : 150,
                "depositpaid" : true,
                "bookingdates" : {
                    "checkin" : "2026-01-15",
                    "checkout" : "2026-01-20"
                },
                "additionalneeds" : "Breakfast"
            }
        """; //JSON сообщение, как в Swagger. Данные, которые отправляем на сервер

        given()  //Возвращает объект типа, в котором RestAssured накапливает настройки запроса.
                .log().all() // Логируем запрос
                .contentType(ContentType.JSON) //Отправка json на сервер
                .body(requestBody) // Тело запроса
                .when() //Когда шлю тело
                .post("/booking") //Метод POST-запрос на /booking
                .then() //Сделал запрос и ожидаю ответ
                .log().all() // Логируем ответ
                .statusCode(200) //Тогда успешная отправка 200 код
                .body("booking.firstname", equalTo("John"))
                .body("booking.lastname", equalTo("Doe"))
                .body("booking.totalprice", equalTo(150))
                .body("booking.depositpaid", equalTo(true))
                .body("booking.bookingdates.checkin", equalTo("2026-01-15"))
                .body("booking.bookingdates.checkout", equalTo("2026-01-20"))
                .body("booking.additionalneeds", equalTo("Breakfast"));
    } // В ответе JSON поле booking.наименование пол должно быть, то значение которое мы отправили
    // То есть это положительный сценарий, мы отправили корректный запрос на сервер,
    // получили 200 ответ с корректными данными
    @Test
    @Story("Negative booking creation")
    @Severity(SeverityLevel.NORMAL)
    @Description("Создание бронирования без обязательных полей")
    void createBookingWithoutRequiredFieldsShouldFail() {
        String requestBody = """
            {
                "firstname" : "John"
            }
        """; //Негативный сценарий, отправляем неполный запрос с неполными данными

        given() //Возвращает объект типа, в котором RestAssured накапливает настройки запроса.
                .log().all() // Логируем запрос
                .contentType(ContentType.JSON) //Отправка json на сервер
                .body(requestBody) // Тело запроса
                .when() //Когда шлю тело
                .post("/booking")  //Метод POST-запрос на /booking
                .then() //Запрос выполнен теперь жду ответа
                .log().all() // Логируем ответ
                .statusCode(500); // API возвращает 500 при неполных данных
    }
}