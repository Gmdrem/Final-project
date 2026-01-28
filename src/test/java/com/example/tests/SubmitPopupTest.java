package com.example.tests;

import com.codeborne.selenide.Configuration;
import com.example.pages.PracticeFormPage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.PageLoadStrategy;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class SubmitPopupTest {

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

    @Test
    void submitFormShowsPopupWithCorrectData() {
        PracticeFormPage form = new PracticeFormPage().openPage();

        // ------------------ Заполняем форму ------------------
        form.setFirstName("John")
                .setLastName("Doe")
                .setEmail("john.doe@test.com")
                .selectGenderMale()
                .setMobile("1234567890")
                .setCurrentAddress("123 Main St")
                .selectState("NCR")
                .selectCity("Delhi")
                .selectHobby("Sports")
                .uploadPicture("src/test/resources/images.jpg");

        // ------------------ Устанавливаем дату через календарь ------------------
        $("#dateOfBirthInput").click();
        $(".react-datepicker__year-select").selectOption("1990");
        $(".react-datepicker__month-select").selectOption("January");
        $$(".react-datepicker__day--001").findBy(visible).click();

        // ------------------ Ввод Subjects ------------------
        form.setSubject("Maths")
                .selectSubjectFromDropdown("Maths");

        form.setSubject("English")
                .selectSubjectFromDropdown("English");

        // ------------------ Submit формы ------------------
        form.submitForm();

        // ------------------ Проверяем popup ------------------
        $("#example-modal-sizes-title-lg")
                .shouldBe(visible)
                .shouldHave(text("Thanks for submitting the form"));

        // Проверяем данные в popup через XPath
        $x("//td[text()='Student Name']/following-sibling::td").shouldHave(text("John Doe"));
        $x("//td[text()='Student Email']/following-sibling::td").shouldHave(text("john.doe@test.com"));
        $x("//td[text()='Gender']/following-sibling::td").shouldHave(text("Male"));
        $x("//td[text()='Mobile']/following-sibling::td").shouldHave(text("1234567890"));
        $x("//td[text()='Date of Birth']/following-sibling::td").shouldHave(text("01 January,1990"));

        // Проверка Subjects (гибко: с пробелом или без)
        $x("//td[text()='Subjects']/following-sibling::td")
                .shouldHave(text("Maths"))
                .shouldHave(text("English"));

        $x("//td[text()='Hobbies']/following-sibling::td").shouldHave(text("Sports"));
        $x("//td[text()='Picture']/following-sibling::td").shouldHave(text("images.jpg"));
        $x("//td[text()='Address']/following-sibling::td").shouldHave(text("123 Main St"));
        $x("//td[text()='State and City']/following-sibling::td").shouldHave(text("NCR Delhi"));

        // ------------------ Закрываем popup ------------------
        $("#closeLargeModal").click();
        $("#example-modal-sizes-title-lg").shouldNotBe(visible);
    }
}
