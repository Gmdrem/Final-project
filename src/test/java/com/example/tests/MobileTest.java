// MobileTest.java
package com.example.tests;

import com.codeborne.selenide.Configuration;
import com.example.pages.PracticeFormPage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.chrome.ChromeOptions;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Condition.*;

public class MobileTest {

    @BeforeAll
    static void setup() {
        ChromeOptions options = new ChromeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);

        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.browserCapabilities = options;
        Configuration.timeout = 10000;

        // медленный ввод
        Configuration.fastSetValue = false;
    }

    // ------------------ НЕВАЛИДНЫЕ MOBILE ------------------

    @Test
    void mobileLatinInvalid() {
        new PracticeFormPage()
                .openPage()
                .setMobile("abcdefghij")  // латиница
                .submitForm();

        $("#userNumber").shouldHave(attributeMatching("validationMessage", ".+"));
    }

    @Test
    void mobileCyrillicInvalid() {
        new PracticeFormPage()
                .openPage()
                .setMobile("абвгдеёжзий")  // кириллица
                .submitForm();

        $("#userNumber").shouldHave(attributeMatching("validationMessage", ".+"));
    }

    @Test
    void mobileSymbolsInvalid() {
        new PracticeFormPage()
                .openPage()
                .setMobile("!@#$%^&*()")  // символы
                .submitForm();

        $("#userNumber").shouldHave(attributeMatching("validationMessage", ".+"));
    }

    @Test
    void mobileTooShortInvalid() {
        new PracticeFormPage()
                .openPage()
                .setMobile("12345")  // меньше 10 цифр
                .submitForm();

        $("#userNumber").shouldHave(attributeMatching("validationMessage", ".+"));
    }

    @Test
    void mobileTooLongInvalid() {
        new PracticeFormPage()
                .openPage()
                .setMobile("1234567890123")  // больше 10 цифр
                .submitForm();

        $("#userNumber").shouldHave(value("1234567890"));
    }
    @Test
    void mobileWithSpacesInvalid() {
        new PracticeFormPage()
                .openPage()
                .setMobile("123 456 7890")  // с пробелами
                .submitForm();

        $("#userNumber").shouldHave(attributeMatching("validationMessage", ".+"));
    }

    @Test
    void mobileEmptyInvalid() {
        new PracticeFormPage()
                .openPage()
                .clearMobile()  // пустое поле
                .submitForm();

        $("#userNumber").shouldHave(attributeMatching("validationMessage", ".+"));
    }

    // ------------------ ВАЛИДНЫЕ MOBILE ------------------

    @Test
    void mobileAllDigitsValid() {
        new PracticeFormPage()
                .openPage()
                .setMobile("1234567890")  // ровно 10 цифр
                .submitForm();

        $("#userNumber").shouldHave(value("1234567890"))
                .shouldNotHave(attributeMatching("validationMessage", ".+"));
    }

    @Test
    void mobileOnlyDigitsValid() {
        new PracticeFormPage()
                .openPage()
                .setMobile("1112223334")  // валидный мобильный номер
                .submitForm();

        $("#userNumber").shouldHave(value("1112223334"))
                .shouldNotHave(attributeMatching("validationMessage", ".+"));
    }
}
