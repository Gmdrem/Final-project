package com.example.tests;

import com.codeborne.selenide.Configuration;
import com.example.pages.PracticeFormPage;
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
    void subjectsLatinValid() {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.setSubject("Maths")
                .selectSubjectFromDropdown("Maths");

        form.subjectShouldContain("Maths");
    }

    @Test
    void subjectsDropdownAppears() {
        new PracticeFormPage().openPage();

        $("#subjectsInput").setValue("Eng");
        $(".subjects-auto-complete__menu-list").should(appear);
    }

    @Test
    void subjectsAddOne() {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.setSubject("Maths")
                .selectSubjectFromDropdown("Maths");

        form.subjectShouldContain("Maths");
    }

    @Test
    void subjectsAddMultiple() {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.setSubject("Maths")
                .selectSubjectFromDropdown("Maths");

        form.setSubject("English")
                .selectSubjectFromDropdown("English");

        form.subjectShouldContain("Maths");
        form.subjectShouldContain("English");
    }

    @Test
    void subjectsCanBeEmpty() {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.clearSubjects()
                .submitForm();

        $("#subjectsInput").shouldBe(empty);
    }

    // ------------------ НЕВАЛИДНЫЕ SUBJECTS ------------------

    @Test
    void subjectsCyrillicInvalid() {
        new PracticeFormPage().openPage();

        $("#subjectsInput").setValue("Математика");
        $(".subjects-auto-complete__menu-list").shouldNot(exist);
    }

    @Test
    void subjectsWithDigitsInvalid() {
        new PracticeFormPage().openPage();

        $("#subjectsInput").setValue("Math123");
        $(".subjects-auto-complete__menu-list").shouldNot(exist);
    }

    @Test
    void subjectsWithSymbolsInvalid() {
        new PracticeFormPage().openPage();

        $("#subjectsInput").setValue("@#$!");
        $(".subjects-auto-complete__menu-list").shouldNot(exist);
    }

    @Test
    void subjectsNonExistentInvalid() {
        new PracticeFormPage().openPage();

        $("#subjectsInput").setValue("Biology123");
        $(".subjects-auto-complete__menu-list").shouldNot(exist);
    }
}
