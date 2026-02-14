package com.example.api; //Пакет, в котором лежит класс
import io.qameta.allure.restassured.AllureRestAssured; //Интеграция RestAssured с Allure
import io.restassured.RestAssured; //Основной класс RestAssured
import org.junit.jupiter.api.BeforeAll; //Аннотация JUnit 5
import io.restassured.http.ContentType; //Enum с типами контента (JSON, XML и т.д.)
import static io.restassured.RestAssured.given;

//Базовый класс для всех API-тестов, хранит общую конфигурацию токен авторизации
public class BaseTest {

    protected static String authToken; //Хранит токен авторизации, который возвращает API

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com"; //Устанавливает базовый URL для всех запросов
     //Метод инициализации
        authToken =
                given() //точка входа в RestAssured
                        .contentType(ContentType.JSON) //Указывает, что тело запроса — JSON
                        .body("""
                            {
                                "username" : "admin",
                                "password" : "password123"
                            }
                        """) //Тело POST-запроса в формате JSON.
                        .when() //когда я отправляю этот запрос
                        .post("/auth") //HTTP POST-запрос на эндпоинт /auth.
                        .then() //тогда я ожидаю, что
                        .statusCode(200) //что сервер вернул HTTP 200 OK
                        .extract() //Означает что мы что то должны извлечь из ответа
                        .path("token"); //Извлекаем поле token из JSON-ответа
    }
}
