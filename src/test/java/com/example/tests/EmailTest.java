package com.example.tests;

import com.codeborne.selenide.Configuration;
import com.example.pages.PracticeFormPage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.chrome.ChromeOptions;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Condition.*;

public class EmailTest {

    @BeforeAll
    static void setup() {
        ChromeOptions options = new ChromeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);

        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.browserCapabilities = options;
        Configuration.timeout = 10000;
        Configuration.fastSetValue = false;   // медленный ввод для наглядности
    }

    // ------------------ ВАЛИДНЫЕ EMAIL ------------------

    // 1. Email латиницей
    @Test
    void emailLatinValid() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.setEmail("test@test.com");
        Thread.sleep(1000);
        form.submitForm();
        Thread.sleep(1000);

        $("#userEmail").shouldHave(value("test@test.com"))
                .shouldNotHave(attributeMatching("validationMessage", ".+"));
    } // проверяем, что браузер не показывает встроенную ошибку валидации. //HTML5 валидация

    // 3. Email с цифрами
    @Test
    void emailWithDigitsValid() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.setEmail("111@test.com");
        Thread.sleep(1000);
        form.submitForm();
        Thread.sleep(1000);

        $("#userEmail").shouldHave(value("111@test.com"))
                .shouldNotHave(attributeMatching("validationMessage", ".+"));
    }

    // 8. Email может быть пустым
    @Test
    void emailEmptyValid() {
        new PracticeFormPage()
                .openPage()
                .clearEmail()
                .submitForm();

        $("#userEmail").shouldBe(empty)
                .shouldNotHave(attributeMatching("validationMessage", ".+"));
    }

    // ------------------ НЕВАЛИДНЫЕ EMAIL ------------------

    // 2. Кириллица
    @Test
    void emailCyrillicInvalid() {
        new PracticeFormPage()
                .openPage()
                .setEmail("тест@test.com")
                .submitForm();

        $("#userEmail").shouldHave(attributeMatching("validationMessage", ".+"));
    } // проверяем, что браузер показывает встроенную ошибку валидации.

    // 4. Символы
    @Test
    void emailWithSymbolsInvalid() {
        new PracticeFormPage()
                .openPage()
                .setEmail("^#$!@test.com")
                .submitForm();

        $("#userEmail").shouldHave(attributeMatching("validationMessage", ".+"));
    }

    // 5. Email с пробелами
    @Test
    void emailWithSpacesInvalid() {
        new PracticeFormPage()
                .openPage()
                .setEmail("test @test.com")
                .submitForm();

        $("#userEmail").shouldHave(attributeMatching("validationMessage", ".+"));
    }

    // 6. Без домена
    @Test
    void emailWithoutDomainInvalid() {
        new PracticeFormPage()
                .openPage()
                .setEmail("test@.com")
                .submitForm();

        $("#userEmail").shouldHave(attributeMatching("validationMessage", ".+"));
    }

    // 7. Без @
    @Test
    void emailWithoutAtInvalid() {
        new PracticeFormPage()
                .openPage()
                .setEmail("testtest.com")
                .submitForm();

        $("#userEmail").shouldHave(attributeMatching("validationMessage", ".+"));
    }
}
