package com.example.tests;

import com.codeborne.selenide.Configuration;
import com.example.pages.PracticeFormPage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.chrome.ChromeOptions;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Condition.*;

public class GenderTest {

    @BeforeAll
    static void setup() {
        ChromeOptions options = new ChromeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);

        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.browserCapabilities = options;
        Configuration.timeout = 10000;
        Configuration.fastSetValue = false;
    }

    // ------------------ Валидные значения ------------------

    @Test
    void genderMale() throws InterruptedException {
        new PracticeFormPage()
                .openPage()
                .selectGenderMale();

        Thread.sleep(1000);
        $("#gender-radio-1").shouldBe(selected);
    }

    @Test
    void genderFemale() throws InterruptedException {
        new PracticeFormPage()
                .openPage()
                .selectGenderFemale();

        Thread.sleep(1000);
        $("#gender-radio-2").shouldBe(selected);
    }

    @Test
    void genderOther() throws InterruptedException {
        new PracticeFormPage()
                .openPage()
                .selectGenderOther();

        Thread.sleep(1000);
        $("#gender-radio-3").shouldBe(selected);
    }

    // ------------------ Валидация обязательности ------------------

    @Test
    void genderCannotBeEmpty() throws InterruptedException {
        new PracticeFormPage()
                .openPage();

        Thread.sleep(2000); // смотрим страницу

        new PracticeFormPage()
                .submitForm();

        Thread.sleep(2000); // смотрим реакцию формы

        $("#gender-radio-1")
                .shouldHave(attributeMatching("validationMessage", ".+"));

        Thread.sleep(3000); // смотрим результат
    }

}
