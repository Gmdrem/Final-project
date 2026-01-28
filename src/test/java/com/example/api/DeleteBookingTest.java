package com.example.api;
import io.qameta.allure.*;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class DeleteBookingTest extends BaseTest {

    @Test
    @Story("Delete existing booking")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Удаление существующего бронирования")
    void deleteBookingSuccessfully() {

        // 1) создаём booking
        int bookingId =
                given()
                        .contentType(ContentType.JSON)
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
                """)
                        .log().all() // Логируем запрос
                        .when()
                        .post("/booking")
                        .then()
                        .log().all() // Логируем ответ
                        .statusCode(200)
                        .extract()
                        .path("bookingid");

        // 2) удаляем созданное booking
        given()
                .log().all() // Логируем запрос
                .cookie("token", authToken)
                .when()
                .delete("/booking/" + bookingId)
                .then()
                .log().all() // Логируем ответ
                .statusCode(201);

        // 3) проверяем, что его больше нет
        given()
                .log().all() // Логируем запрос
                .when()
                .get("/booking/" + bookingId)
                .then()
                .log().all() // Логируем ответ
                .statusCode(404);
    }

    @Test
    @Story("Delete non-existing booking")
    @Severity(SeverityLevel.NORMAL)
    @Description("Попытка удаления несуществующего бронирования")
    void deleteNonExistingBookingShouldFail() {

        int bookingId = 999999999;

        given()
                .log().all() // Логируем запрос
                .cookie("token", authToken)
                .when()
                .delete("/booking/" + bookingId)
                .then()
                .log().all() // Логируем ответ
                .statusCode(405); // если booking не найден
    }
}
