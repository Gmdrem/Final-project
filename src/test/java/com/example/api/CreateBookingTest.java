package com.example.api; //Пакет для API-тестов

import io.restassured.http.ContentType; //Enum RestAssured с типами контента
import org.junit.jupiter.api.Test; //Аннотация JUnit 5
import io.qameta.allure.*; //Аннотации Allure
import static io.restassured.RestAssured.*; //Static import методов RestAssured
import static org.hamcrest.Matchers.*; //Используются в .body() для проверок ответа

//Класс тестов создания бронирования.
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
                .post("/booking") //Метод POST-запрос на /booking (Создание брони)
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
    } // Мы отправляем корректный JSON, ожидаем 200 OK и проверяем, что сервер вернул те же данные, которые мы отправили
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
    } //отправляем неполный JSON и проверяем, что сервер возвращает ошибку
}