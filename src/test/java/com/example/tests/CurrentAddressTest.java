package com.example.tests;

import com.codeborne.selenide.Configuration;
import com.example.pages.PracticeFormPage;
import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import io.qameta.allure.Severity;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.Description;
import io.qameta.allure.SeverityLevel;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.chrome.ChromeOptions;
import io.qameta.allure.selenide.AllureSelenide;
import static com.codeborne.selenide.logevents.SelenideLogger.addListener;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.logevents.SelenideLogger.step;

@Epic("Practice Form")
@Feature("Current Address field")
@ExtendWith(AllureJunit5.class)
public class CurrentAddressTest {

    @BeforeAll
    static void setup() {
        ChromeOptions options = new ChromeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);

        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.browserCapabilities = options;
        Configuration.timeout = 10000;

        // медленный ввод для наглядности
        Configuration.fastSetValue = false;

        addListener("AllureSelenide", new AllureSelenide()
                .screenshots(true)
                .savePageSource(true));
    }

    // ------------------ ВАЛИДНЫЕ ЗАПОЛНЕНИЯ ------------------
    @Test
    @Story("Ввод латиницы")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Проверка ввода латинских символов в поле Current Address")
    void currentAddressLatin() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.setCurrentAddress("123 Main Street");
        Thread.sleep(1000);
        form.submitForm();
        Thread.sleep(1000);

        $("#currentAddress").shouldHave(value("123 Main Street"));
    }

    @Test
    @Description("Проверка ввода кириллицы в поле Current Address")
    void currentAddressCyrillic() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.setCurrentAddress("ул. Ленина 10");
        Thread.sleep(1000);
        form.submitForm();
        Thread.sleep(1000);

        $("#currentAddress").shouldHave(value("ул. Ленина 10"));
    }

    @Test
    @Description("Проверка ввода чисел в поле Current Address")
    void currentAddressNumbers() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.setCurrentAddress("9876543210");
        Thread.sleep(1000);
        form.submitForm();
        Thread.sleep(1000);

        $("#currentAddress").shouldHave(value("9876543210"));
    }

    @Test
    @Description("Проверка ввода символов в поле Current Address")
    void currentAddressSymbols() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.setCurrentAddress("@!#$%^&*()");
        Thread.sleep(1000);
        form.submitForm();
        Thread.sleep(1000);

        $("#currentAddress").shouldHave(value("@!#$%^&*()"));
    }

    @Test
    @Description("Проверка ввода различных символов в поле Current Address")
    void currentAddressCombined() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.setCurrentAddress("ул. Ленина 10, Apt#5, Moscow");
        Thread.sleep(1000);
        form.submitForm();
        Thread.sleep(1000);

        $("#currentAddress").shouldHave(value("ул. Ленина 10, Apt#5, Moscow"));
    }

    // ------------------ ПУСТОЕ ПОЛЕ ------------------

    @Test
    @Description("Проверка пустого поля Current Address")
    void currentAddressEmpty() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.clearCurrentAddress();
        Thread.sleep(1000);
        form.submitForm();
        Thread.sleep(1000);

        $("#currentAddress").shouldBe(empty); // поле пустое
    }
}
