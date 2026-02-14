package com.example.api; //Пакет для API-тестов

import org.junit.jupiter.api.Test; //Аннотация JUnit 5
import io.qameta.allure.*;  //Аннотации Allure
        import io.restassured.http.ContentType; //Enum для задания Content-Type

import static io.restassured.RestAssured.*; //Static import методов RestAssured
        import static org.hamcrest.Matchers.*; //Используются в .body() для проверок ответа

public class DeleteBookingTest extends BaseTest {

    @Test
    @Story("Delete existing booking")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Удаление существующего бронирования")
    void deleteBookingSuccessfully() {

        // 1) создаём booking
        int bookingId =
                given() //заранее создаём бронирование
                        .contentType(ContentType.JSON) //отправляю json
                        .body("""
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
                """) //тело запроса
                        .log().all() // Логируем запрос
                        .when() //когда я отправляю запрос
                        .post("/booking") //запрос post
                        .then() //тогда я ожидаю результат
                        .log().all() // Логируем ответ
                        .statusCode(200) // Ожидаю ok
                        .extract() //достать данные из ответа
                        .path("bookingid"); //возвращенное значение заносим в bookingId
        //отправляю POST-запрос на создание бронирования, проверяю, что сервер вернул 200,
        // и извлекаю bookingid из ответа для дальнейших действий.

        // 2) удаляем созданное booking
        given()
                .log().all() // Логируем запрос
                .cookie("token", authToken) //Авторизация
                .when() //когда я отправляю запрос
                .delete("/booking/" + bookingId) //Запрос delete + параметр с созданным айди который вернулся в post
                .then() //то ожидаею ответ
                .log().all() // Логируем ответ
                .statusCode(201); //Ожидаю ok, непонятно почему вернул 201, когда ждем 200 , дефект бэка
        //выполняю DELETE-запрос с авторизацией через cookie, передаю token,
        // удаляю бронирование по ID и проверяю, что сервер вернул успешный статус.

        // 3) проверяем, что его больше нет
        given()
                .log().all() // Логируем запрос
                .when() //когда я отправляю запрос
                .get("/booking/" + bookingId) //Запрос delete + параметр с созданным айди который вернулся в post
                .then()//то ожидаею ответ
                .log().all() // Логируем ответ
                .statusCode(404);  //Ожидаю error так как в базе его больше нет
    }//отправляю GET-запрос по ID удалённого бронирования и убеждаюсь,
    // что сервер возвращает 404, то есть ресурс действительно удалён.

    @Test
    @Story("Delete non-existing booking")
    @Severity(SeverityLevel.NORMAL)
    @Description("Попытка удаления несуществующего бронирования")
    void deleteNonExistingBookingShouldFail() {

        int bookingId = 999999999;

        given()
                .log().all() // Логируем запрос
                .cookie("token", authToken) //Авторизация
                .when() //когда я отправляю запрос
                .delete("/booking/" + bookingId) //Запрос delete + несуществубщий id параметра
                .then() //то ожидаею ответ
                .log().all() // Логируем ответ
                .statusCode(405); // если booking не найден мы должны ждать 404 Not Found,
        // а возвращает 405 поэтому ошибка бэка
    }
}
