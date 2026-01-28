package com.example.tests;

import com.codeborne.selenide.Configuration;
import com.example.pages.PracticeFormPage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.chrome.ChromeOptions;

import static com.codeborne.selenide.Condition.selected;

public class HobbiesTest {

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
    }

    // ------------------ ВАЛИДНЫЕ HOBBIES ------------------

    @Test
    void hobbySportsSelected() {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.selectHobby("Sports");
        form.hobbyShouldBeSelected("Sports");
    }

    @Test
    void hobbyReadingSelected() {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.selectHobby("Reading");
        form.hobbyShouldBeSelected("Reading");
    }

    @Test
    void hobbyMusicSelected() {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.selectHobby("Music");
        form.hobbyShouldBeSelected("Music");
    }

    @Test
    void hobbiesAllSelected() {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.selectHobby("Sports")
                .selectHobby("Reading")
                .selectHobby("Music");

        form.hobbyShouldBeSelected("Sports")
                .hobbyShouldBeSelected("Reading")
                .hobbyShouldBeSelected("Music");
    }

    @Test
    void hobbiesDeselectCheckbox() {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.selectHobby("Sports")
                .hobbyShouldBeSelected("Sports")
                .deselectHobby("Sports")
                .hobbyShouldNotBeSelected("Sports");
    }

    @Test
    void hobbiesCanBeEmpty() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        // Проверяем, что все чекбоксы изначально не выбраны
        form.hobbyShouldNotBeSelected("Sports")
                .hobbyShouldNotBeSelected("Reading")
                .hobbyShouldNotBeSelected("Music");
        Thread.sleep(1000);
        // Нажимаем Submit без выбора чекбоксов
        form.submitForm();
        Thread.sleep(1000);

    }
}
