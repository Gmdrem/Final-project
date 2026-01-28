package com.example.tests;

import com.codeborne.selenide.Configuration;
import com.example.pages.PracticeFormPage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.chrome.ChromeOptions;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Condition.*;

public class DateOfBirthTest {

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


    // 1. Проверка, что календарь открывается
    @Test
    void dateOfBirthCalendarOpens() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();
        form.openDatePicker();
        Thread.sleep(1000);
        $(".react-datepicker").shouldBe(visible);
    }

    // 2. Выбор даты через календарь
    @Test
    void dateOfBirthSelectFromCalendar() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        // Открываем календарь и выбираем дату
        form.selectDateFromCalendar(10, "January", "2000");

        form.submitForm();
        Thread.sleep(1000);
        form.dateOfBirthShouldBe("10 Jan 2000");
    }

    // 3. Изменение даты через календарь
    @Test
    void dateOfBirthChangeDate() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();
        form.selectDateFromCalendar(1, "January", "1990");
        Thread.sleep(1000);
        form.selectDateFromCalendar(20, "February", "1992");
        Thread.sleep(1000);
        form.submitForm();
        Thread.sleep(1000);
        form.dateOfBirthShouldBe("20 Feb 1992");
    }

    // 4. Проверка, что нельзя выбрать будущую дату (по форме можно, поэтому считаю что дефект фронта)
    @Test
    void dateOfBirthCannotBeFuture() {
        PracticeFormPage form = new PracticeFormPage().openPage();
        form.selectDateFromCalendar(10, "January", "2100");// будущая дата
        form.submitForm();

        // Проверяем, что браузер не принимает значение (validationMessage)
        $("#dateOfBirthInput").shouldHave(attributeMatching("validationMessage", ".+"));
    }

    // 5. Проверка пустого поля
    @Test
    void dateOfBirthCannotBeEmpty() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();
        // Очищаем дату рождения
        form.clearDateOfBirth();
        Thread.sleep(1000);
        // Нажимаем Submit
        form.submitForm();
        Thread.sleep(1000);
        // Проверяем, что модальное окно с результатами НЕ открылось
        $("#example-modal-sizes-title-lg").shouldNot(exist);
    }
}
