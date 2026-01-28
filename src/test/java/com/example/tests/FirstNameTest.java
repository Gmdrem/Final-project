package com.example.tests;

import com.codeborne.selenide.Configuration;
import com.example.pages.PracticeFormPage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.PageLoadStrategy;
import static com.codeborne.selenide.Selenide.$; // для $
import com.codeborne.selenide.Condition; // для Condition


import static com.codeborne.selenide.Selenide.$;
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

        // ввод текста медленно, а не сразу вставкой
        Configuration.fastSetValue = false;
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
                .shouldNotHave(cssClass("is-invalid"));
    }

    @Test
    void firstNameCyrillic() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.setFirstName("Иван");
        Thread.sleep(1000);
        form.submitForm();
        Thread.sleep(1000);

        $("#firstName").shouldHave(value("Иван"))
                .shouldNotHave(cssClass("is-invalid"));
    }

    @Test
    void firstNameWithSpace() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.setFirstName("John Paul");
        Thread.sleep(1000);
        form.submitForm();
        Thread.sleep(1000);

        $("#firstName").shouldHave(value("John Paul"))
                .shouldNotHave(cssClass("is-invalid"));
    }

    @Test
    void firstNameWithDigits() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.setFirstName("John123");
        Thread.sleep(1000);
        form.submitForm();
        Thread.sleep(1000);

        $("#firstName").shouldHave(value("John123"))
                .shouldNotHave(cssClass("is-invalid"));
    }

    @Test
    void firstNameWithSymbols() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.setFirstName("@John!");
        Thread.sleep(1000);
        form.submitForm();
        Thread.sleep(1000);

        $("#firstName").shouldHave(value("@John!"))
                .shouldNotHave(cssClass("is-invalid"));
    }

    // ------------------ Тест валидации пустого поля ------------------


    @Test
    void firstNameEmpty() {
        new PracticeFormPage()
                .openPage()
                .clearFirstName()
                .submitForm();

        // Проверяем, что поле пустое и браузер считает его invalid
        $("#firstName").shouldBe(Condition.empty); // поле пустое
        $("#firstName").shouldHave(Condition.attributeMatching("validationMessage", ".+"));
        // validationMessage содержит текст ошибки браузера
    }
}
