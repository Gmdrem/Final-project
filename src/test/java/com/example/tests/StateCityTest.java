package com.example.tests;

import com.codeborne.selenide.Configuration;
import com.example.pages.PracticeFormPage;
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
    void selectStateAndCity() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        // Выбираем страну
        form.selectState("NCR");
        Thread.sleep(1000);

        // Проверяем, что поле City стало активным
        $("#city input").shouldBe(enabled);

        // Выбираем город
        form.selectCity("Delhi");
        Thread.sleep(1000);

        // Проверяем, что выбранный город корректен
        $("#city").shouldHave(text("Delhi"));
    }

    @Test
    void cityActivationDependsOnState() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        // Сначала City неактивен
        $("#city input").shouldBe(disabled);
        Thread.sleep(1000);

        // Выбираем State
        form.selectState("Uttar Pradesh");
        Thread.sleep(1000);

        // После выбора State City активен
        $("#city input").shouldBe(enabled);
    }

    @Test
    void changeStateAfterCitySelected() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        // Выбираем State и City
        form.selectState("NCR");
        Thread.sleep(1000);
        form.selectCity("Gurgaon");
        Thread.sleep(1000);

        // Меняем State
        form.selectState("Uttar Pradesh");
        Thread.sleep(1000);

        // Проверяем, что City сбросился (не выбран)
        $("#city input").shouldBe(empty);
    }

    // ------------------ НЕВАЛИДНЫЕ/ОБЯЗАТЕЛЬНЫЕ ПОЛЯ ------------------

    @Test
    void stateCannotBeEmpty() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        // Нажимаем Submit без выбора State
        form.submitForm();
        Thread.sleep(1000);

        // Проверка, что поле State не выбрано
        $("#state input").shouldBe(empty);
    }

    @Test
    void cityCannotBeEmpty() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        // Выбираем State
        form.selectState("NCR");
        Thread.sleep(1000);

        // Нажимаем Submit без выбора City
        form.submitForm();
        Thread.sleep(1000);

        // Проверка, что поле City пустое
        $("#city input").shouldBe(empty);
    }
}
