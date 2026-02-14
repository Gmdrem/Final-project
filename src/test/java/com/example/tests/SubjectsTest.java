package com.example.tests;

import com.codeborne.selenide.Configuration;
import com.example.pages.PracticeFormPage;
import io.qameta.allure.Description;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.chrome.ChromeOptions;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;

public class SubjectsTest {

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

    // ------------------ ВАЛИДНЫЕ SUBJECTS ------------------

    @Test
    @Description("Проверка, что выбирается значение Maths и его поиск.") //Описание в аллюре
    void subjectsLatinValid() {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.setSubject("Maths") //вводим в поле Subjects слово Maths.
         .selectSubjectFromDropdown("Maths"); //выбираем значение из автокомплита

        form.subjectShouldContain("Maths"); //проверяем, что выбранное значение отобразилось в списке.
    }

    @Test
    @Description("Проверка, что короткое eng отображается в выпадающем списке.") //Описание в аллюре
    void subjectsDropdownAppears() throws InterruptedException {
        new PracticeFormPage().openPage();

        $("#subjectsInput").setValue("Eng"); //Вводим первые буквы предмета Eng
        Thread.sleep(1000);
        $(".subjects-auto-complete__menu-list").should(appear); //Проверяем, что автокомплит открылся
        Thread.sleep(1000);
    }

    @Test
    @Description("Проверка, что добавляется одно значение и отображается.") //Описание в аллюре
    void subjectsAddOne() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.setSubject("Maths") //вводим в поле Subjects слово Maths.
                .selectSubjectFromDropdown("Maths");  //выбираем значение из автокомплита
        Thread.sleep(1000);
        form.subjectShouldContain("Maths"); //проверяем, что выбранное значение отобразилось в списке.
        Thread.sleep(1000);
    }

    @Test
    @Description("Проверка, что добавляется два значение и оба отображается.") //Описание в аллюре
    void subjectsAddMultiple() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.setSubject("Maths")
                .selectSubjectFromDropdown("Maths");
        Thread.sleep(1000);
        form.setSubject("English")
                .selectSubjectFromDropdown("English");
        Thread.sleep(1000);
        form.subjectShouldContain("Maths");
        Thread.sleep(1000);
        form.subjectShouldContain("English");
        Thread.sleep(1000);
    }

    @Test
    void subjectsCanBeEmpty() {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.clearSubjects() //очищает поле
                .submitForm(); //отправка формы

        $("#subjectsInput").shouldBe(empty); //Проверяем, что поле пустое
    }

    // ------------------ НЕВАЛИДНЫЕ SUBJECTS ------------------
 //Эти тесты проверяют, что невалидные данные не выбираются в автокомплите
    @Test
    void subjectsCyrillicInvalid() {
        new PracticeFormPage().openPage();

        $("#subjectsInput").setValue("Математика");
        $(".subjects-auto-complete__menu-list").shouldNot(exist);
        //проверяет, что элемент не существует на странице.
    }

    @Test
    void subjectsWithDigitsInvalid() {
        new PracticeFormPage().openPage();

        $("#subjectsInput").setValue("Math123");
        $(".subjects-auto-complete__menu-list").shouldNot(exist);
        //проверяет, что элемент не существует на странице.
    }

    @Test
    void subjectsWithSymbolsInvalid() {
        new PracticeFormPage().openPage();

        $("#subjectsInput").setValue("@#$!");
        $(".subjects-auto-complete__menu-list").shouldNot(exist);
        //проверяет, что элемент не существует на странице.
    }

    @Test
    void subjectsNonExistentInvalid() {
        new PracticeFormPage().openPage();

        $("#subjectsInput").setValue("Biology123");
        $(".subjects-auto-complete__menu-list").shouldNot(exist);
        //проверяет, что элемент не существует на странице.
    }
}