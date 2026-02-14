package com.example.tests;

import com.codeborne.selenide.Configuration;
import com.example.pages.PracticeFormPage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.chrome.ChromeOptions;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Condition.*;

public class LastNameTest {

    @BeforeAll
    static void setup() {
        ChromeOptions options = new ChromeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);

        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.browserCapabilities = options;
        Configuration.timeout = 10000;
        Configuration.fastSetValue = false;         // медленный ввод для наглядности

    }

    // ------------------ Тесты корректного заполнения ------------------

    @Test
    void lastNameLatin() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.setLastName("Smith");
        Thread.sleep(1000);
        form.submitForm();
        Thread.sleep(1000);

        $("#lastName").shouldHave(value("Smith"))
                .shouldNotHave(cssClass("is-invalid"));
    }

    @Test
    void lastNameCyrillic() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.setLastName("Иванов");
        Thread.sleep(1000);
        form.submitForm();
        Thread.sleep(1000);

        $("#lastName").shouldHave(value("Иванов"))
                .shouldNotHave(cssClass("is-invalid"));
    }

    @Test
    void lastNameWithSpace() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.setLastName("Van Helsing");
        Thread.sleep(1000);
        form.submitForm();
        Thread.sleep(1000);

        $("#lastName").shouldHave(value("Van Helsing"))
                .shouldNotHave(cssClass("is-invalid"));
    }

    @Test
    void lastNameWithDigits() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.setLastName("Smith123");
        Thread.sleep(1000);
        form.submitForm();
        Thread.sleep(1000);

        $("#lastName").shouldHave(value("Smith123"))
                .shouldNotHave(cssClass("is-invalid"));
    }

    @Test
    void lastNameWithSymbols() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.setLastName("@Smith!");
        Thread.sleep(1000);
        form.submitForm();
        Thread.sleep(1000);

        $("#lastName").shouldHave(value("@Smith!"))
                .shouldNotHave(cssClass("is-invalid"));
    }

    // ------------------ Тест валидации пустого поля ------------------
    // В первом варианте создаётся переменная form, и тест пишется пошагово
    // Во втором варианте используется цепочка вызовов (fluent interface) читается как сценарий.
    @Test
    void lastNameEmpty() {
        new PracticeFormPage()
                .openPage()
                .clearLastName()
                .submitForm();

        // Проверяем, что поле пустое и браузер считает его invalid
        $("#lastName").shouldBe(empty);
        // validationMessage содержит текст ошибки браузера
        // браузерная HTML5 валидация
        $("#lastName").shouldHave(attributeMatching("validationMessage", ".+"));
    }
}
