package com.example.tests;

import com.codeborne.selenide.Configuration;
import com.example.pages.PracticeFormPage;
import io.qameta.allure.Description;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.chrome.ChromeOptions;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Condition.*;

public class StateCityTest {

    @BeforeAll
    static void setup() {
        ChromeOptions options = new ChromeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);

        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.browserCapabilities = options;
        Configuration.timeout = 10000;

        Configuration.fastSetValue = false; // медленный ввод для наглядности
    }

    // ------------------ ВАЛИДНЫЕ ВАРИАНТЫ ------------------

    @Test
    @Description("Проверяет зависимость активности City от State") //Описание в аллюре
    void selectStateAndCity() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.selectState("NCR"); // Выбираем страну
        Thread.sleep(1000);

        $("#city input").shouldBe(enabled); // Проверяем, что поле City стало активным

        form.selectCity("Delhi");  // Выбираем город
        Thread.sleep(1000);

        $("#city").shouldHave(text("Delhi")); // Проверяем, что выбранный город корректен
    } //Тут проверяется и зависимость City от State, и корректность выбора конкретного города.

    @Test
    @Description("Проверяет, что поле city активен после выбора State") //Описание в аллюре
    void cityActivationDependsOnState() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        $("#city input").shouldBe(disabled);  // Сначала City неактивен
        Thread.sleep(1000);

        form.selectState("Uttar Pradesh");  // Выбираем State
        Thread.sleep(1000);

        $("#city input").shouldBe(enabled); // После выбора State City активен, но поле не заполнено
        $("#city .css-1uccc91-singleValue").shouldNot(exist); //Проверяет что поле пустое

    } //Проверить только зависимость активности City от выбора State, без выбора конкретного города.

    @Test
    @Description("Проверяет сброс поля City при смене State.(Тут дефект фронта)") //Описание в аллюре
    void changeStateAfterCitySelected() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.selectState("NCR");  // Выбираем State
        Thread.sleep(1000);
        form.selectCity("Gurgaon"); // Выбираем City
        Thread.sleep(1000);

        form.selectState("Uttar Pradesh");   // Меняем State
        Thread.sleep(1000);

        $("#city input").shouldBe(empty);  // Проверяем, что City сбросился (не выбран)
        $("#city .css-1uccc91-singleValue").shouldNot(exist); //Должна упасть ошибка!!!
    }

    // ------------------ НЕВАЛИДНЫЕ/ОБЯЗАТЕЛЬНЫЕ ПОЛЯ ------------------

    @Test
    @Description("Сабмитим форму без выбора State.") //Описание в аллюре
    void stateCannotBeEmpty() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.submitForm();         // Нажимаем Submit без выбора State
        Thread.sleep(1000);

        $("#state input").shouldBe(empty);  // Проверка, что поле State не выбрано
        $("#city .css-1uccc91-singleValue").shouldNot(exist); //Проверяет что поле city пустое

    } //В Selenide / JUnit это делается просто: достаточно нажать Submit и не делать никаких дополнительных проверок,
    // потому что если бы страница упала или произошёл JavaScript/серверный сбой, тест сам бы упал с исключением.

    @Test
    @Description("Выбираем State, не выбираем City.") //Описание в аллюре
    void cityCannotBeEmpty() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.selectState("NCR");  // Выбираем State
        Thread.sleep(1000);

        form.submitForm();  // Нажимаем Submit без выбора City
        Thread.sleep(1000);

        $("#city input").shouldBe(empty); // Проверка, что поле City пустое
        $("#city .css-1uccc91-singleValue").shouldNot(exist); //Проверяет что поле city пустое
    }
}
