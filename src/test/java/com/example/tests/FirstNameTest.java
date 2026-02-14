package com.example.tests;

import com.codeborne.selenide.Configuration;
import com.example.pages.PracticeFormPage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.PageLoadStrategy;
import static com.codeborne.selenide.Selenide.$; // для $
import com.codeborne.selenide.Condition; // для Condition
import static com.codeborne.selenide.Condition.*;

public class FirstNameTest {

    @BeforeAll
    static void setup() {
        ChromeOptions options = new ChromeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);

        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.browserCapabilities = options;
        Configuration.timeout = 10000;
        Configuration.fastSetValue = false;          // ввод текста медленно, а не сразу вставкой
    }

    // ------------------ Тесты корректного заполнения ------------------

    @Test
    void firstNameLatin() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.setFirstName("John");
        Thread.sleep(1000); // наглядно видим ввод
        form.submitForm();
        Thread.sleep(1000); // наглядно видим результат

        $("#firstName").shouldHave(value("John"))
                .shouldNotHave(cssClass("is-invalid")); //проверяется через CSS-класс фронтенда
    }

    @Test
    void firstNameCyrillic() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.setFirstName("Иван");
        Thread.sleep(1000);
        form.submitForm();
        Thread.sleep(1000);

        $("#firstName").shouldHave(value("Иван"))
                .shouldNotHave(cssClass("is-invalid")); //проверяется через CSS-класс фронтенда
    }

    @Test
    void firstNameWithSpace() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.setFirstName("John Paul");
        Thread.sleep(1000);
        form.submitForm();
        Thread.sleep(1000);

        $("#firstName").shouldHave(value("John Paul"))
                .shouldNotHave(cssClass("is-invalid")); //проверяется через CSS-класс фронтенда
    }

    @Test
    void firstNameWithDigits() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.setFirstName("John123");
        Thread.sleep(1000);
        form.submitForm();
        Thread.sleep(1000);

        $("#firstName").shouldHave(value("John123"))
                .shouldNotHave(cssClass("is-invalid")); //проверяется через CSS-класс фронтенда
    }

    @Test
    void firstNameWithSymbols() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.setFirstName("@John!");
        Thread.sleep(1000);
        form.submitForm();
        Thread.sleep(1000);

        $("#firstName").shouldHave(value("@John!"))
                .shouldNotHave(cssClass("is-invalid")); //проверяется через CSS-класс фронтенда
    }

    // ------------------ Тест валидации пустого поля ------------------
    // В первом варианте создаётся переменная form, и тест пишется пошагово
    // Во втором варианте используется цепочка вызовов (fluent interface) читается как сценарий.

    @Test
    void firstNameEmpty() {
        new PracticeFormPage()
                .openPage() //Открываем страницу
                .clearFirstName() //Очищаем поле First Name
                .submitForm(); //Отправляем форму

        // Проверяем, что поле пустое и браузер считает его invalid
        $("#firstName").shouldBe(Condition.empty); // поле пустое
        $("#firstName").shouldHave(Condition.attributeMatching("validationMessage", ".+"));
        // validationMessage содержит текст ошибки браузера
    }
}
