package com.example.api;

import org.junit.jupiter.api.Test;
import io.qameta.allure.*;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class GetBookingsTest extends BaseTest { // Класс наследуется от BaseTest

    @Test
    @Story("Get all bookings")
    @Severity(SeverityLevel.NORMAL)
    @Description("Получение списка всех бронирований")
    void getAllBookings() {
        when()//Когда шлю запрос
                .get("/booking")//Метод GET-запрос на /booking
                .then() //Сделал запрос и ожидаю ответ
                .log().all() // Логируем ответ
                .statusCode(200) //Тогда успешная отправка 200 код
                .body("size()", greaterThan(0)); // проверяем что вернулся список
    } //JUnit-тест, который возвращает все строки бронирования

    @Test
    @Story("Get booking by id")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Получение бронирования по существующему ID")
    void getBookingById() {
        int bookingId = 2; //Конкретное бронирование ID = 1 (оно существует в публичном API)
        //Фактический запрос: GET https://restful-booker.herokuapp.com/booking/1
        when() //Когда шлю запрос
                .get("/booking/" + bookingId) //Метод GET-запрос на /booking
                .then() //Сделал запрос и ожидаю ответ
                .log().all() // Логируем ответ
                .statusCode(200) //Тогда успешная отправка 200 код
                .body("firstname", notNullValue()) //проверка (assert) содержимого firstname в HTTP-ответа
                .body("lastname", notNullValue()); //проверка (assert) содержимого lastname в HTTP-ответа
    } //JUnit-тест, который возвращает одну выбранную строку бронирования
}
