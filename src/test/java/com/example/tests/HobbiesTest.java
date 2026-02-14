package com.example.tests;

import com.codeborne.selenide.Configuration;
import com.example.pages.PracticeFormPage;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.chrome.ChromeOptions;

import static com.codeborne.selenide.Condition.attributeMatching;
import static com.codeborne.selenide.Condition.selected;
import static com.codeborne.selenide.Selenide.$;

public class HobbiesTest {

    @BeforeAll
    static void setup() {
        ChromeOptions options = new ChromeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);

        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.browserCapabilities = options;
        Configuration.timeout = 10000;
        Configuration.fastSetValue = false;  // медленный ввод для наглядности
    }

    // ------------------ ВАЛИДНЫЕ HOBBIES ------------------

    @Test
    void hobbySportsSelected() {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.selectHobby("Sports"); //кликаем по чекбоксу Sports
        form.hobbyShouldBeSelected("Sports"); //проверяем, что чекбокс выбран
        $("#hobbies-checkbox-1").shouldNotHave(attributeMatching("validationMessage", ".+"));

    }

    @Test
    void hobbyReadingSelected() {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.selectHobby("Reading"); //кликаем по чекбоксу Reading
        form.hobbyShouldBeSelected("Reading"); //проверяем, что чекбокс выбран
        $("#hobbies-checkbox-2").shouldNotHave(attributeMatching("validationMessage", ".+"));

    }

    @Test
    void hobbyMusicSelected() {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.selectHobby("Music"); //кликаем по чекбоксу Music
        form.hobbyShouldBeSelected("Music"); //проверяем, что чекбокс выбран
        $("#hobbies-checkbox-3").shouldNotHave(attributeMatching("validationMessage", ".+"));

    }

    @Test
    void hobbiesAllSelected() {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.selectHobby("Sports") //кликаем по чекбоксу Sports
                .selectHobby("Reading") //кликаем по чекбоксу Reading
                .selectHobby("Music"); //кликаем по чекбоксу Music

        form.hobbyShouldBeSelected("Sports")
                .hobbyShouldBeSelected("Reading")
                .hobbyShouldBeSelected("Music");  //проверяем, что все чекбоксы выбраны
        $("#hobbies-checkbox-1").shouldNotHave(attributeMatching("validationMessage", ".+"));

    }

    @Test
    @Description("Проверка что чекбокс снимается после выбора")
    void hobbiesDeselectCheckbox() {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.selectHobby("Sports") //Метод выбирает чекбокс по названию "Sports"
                .hobbyShouldBeSelected("Sports")   //Проверка, что чекбокс выбран
                .deselectHobby("Sports") //Метод снимает выбор чекбокса, если он был выбран.
                .hobbyShouldNotBeSelected("Sports"); //Проверка, что чекбокс не выбран:
        $("#hobbies-checkbox-1").shouldNotHave(attributeMatching("validationMessage", ".+"));

    }

    @Test
    @Description("Проверяем, что все чекбоксы изначально не выбраны")
    void hobbiesCanBeEmpty() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        // Проверяем, что все чекбоксы изначально не выбраны
        form.hobbyShouldNotBeSelected("Sports")
                .hobbyShouldNotBeSelected("Reading")
                .hobbyShouldNotBeSelected("Music");
        Thread.sleep(1000);
        form.submitForm();        // Нажимаем Submit без выбора чекбоксов
        Thread.sleep(1000);
        $("#hobbies-checkbox-1").shouldNotHave(attributeMatching("validationMessage", ".+"));
        //Тут мы проверяем что страница не упала, если не выбран ни один чекбокс
    }
}
