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
                .openPage() //открываем страницу
                .selectGenderMale(); //кликаем по радио-кнопке Male

        Thread.sleep(1000);
        $("#gender-radio-1").shouldBe(selected); //проверяем, что radio-input выбран
    } //selected — это selenide-проверка, что input находится в состоянии checked

    @Test
    void genderFemale() throws InterruptedException {
        new PracticeFormPage()
                .openPage() //открываем страницу
                .selectGenderFemale(); //кликаем по радио-кнопке Female

        Thread.sleep(1000);
        $("#gender-radio-2").shouldBe(selected); //проверяем, что radio-input выбран
    } //selected — это selenide-проверка, что input находится в состоянии checked

    @Test
    void genderOther() throws InterruptedException {
        new PracticeFormPage()
                .openPage() //открываем страницу
                .selectGenderOther(); //кликаем по радио-кнопке Other

        Thread.sleep(1000);
        $("#gender-radio-3").shouldBe(selected);
    } //selected — это selenide-проверка, что input находится в состоянии checked

    // ------------------ Валидация обязательности ------------------
    //Проверяем, что нельзя отправить форму без выбора пола
    @Test
    void genderCannotBeEmpty() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage(); //создаётся объект объект страница и открывается
        //Результат сохраняется в переменную form
        form.submitForm(); //ничего не отмечаем а отправляем страницу как она есть

        Thread.sleep(2000); // смотрим реакцию формы

        $("#gender-radio-1") //находим radio-input Male
                .shouldHave(attributeMatching("validationMessage", ".+"));
          //validationMessage — встроенное сообщение браузера
        //".+" — означает строка не пустая
        Thread.sleep(3000); // смотрим результат
    } //Валидация применяется ко всей группе radio-кнопок, но браузер показывает её на первом элементе группы gender-radio-1

}
