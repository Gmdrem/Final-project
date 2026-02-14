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
        Configuration.fastSetValue = false;   // медленный ввод для наглядности
    }

    @Test
    void submitFormShowsPopupWithCorrectData() {
        PracticeFormPage form = new PracticeFormPage().openPage();

        // ------------------ Заполняем форму ------------------
        form.setFirstName("John") //Вводим имя
                .setLastName("Doe") //Вводим фамилию
                .setEmail("john.doe@test.com") //Вводим почту
                .selectGenderMale() //Выбираем пол
                .setMobile("1234567890") //Вводим номер телефона
                .setCurrentAddress("123 Main St") //Вводим адрес
                .selectState("NCR") //Выбираем страну
                .selectCity("Delhi") //Выбираем город
                .selectHobby("Sports") //Выбираем хобби
                .uploadPicture("src/test/resources/images.jpg"); //Добавляем файл

        // ------------------ Устанавливаем дату через календарь ------------------
        $("#dateOfBirthInput").click(); //Открываем календарь через клик по полю.
        $(".react-datepicker__year-select").selectOption("1990"); //Выбираем год через селект
        $(".react-datepicker__month-select").selectOption("January"); //Выбираем месяц через селект
        $$(".react-datepicker__day--001").findBy(visible).click(); //Выбираем день через селект

        // ------------------ Ввод Subjects ------------------
        form.setSubject("Maths") //Вводим предмет в поле Subjects.
                .selectSubjectFromDropdown("Maths"); //Выбираем нужный предмет из выпадающего автокомплита.

        form.setSubject("English") //Вводим предмет в поле Subjects.
                .selectSubjectFromDropdown("English"); //Выбираем нужный предмет из выпадающего автокомплита.

        // ------------------ Submit формы ------------------
        form.submitForm(); //Нажимаем кнопку Submit.
         //После сабмита появляется всплывающее окно (popup) с введёнными данными.
        // ------------------ Проверяем popup ------------------
        $("#example-modal-sizes-title-lg")
                .shouldBe(visible) //Проверяем, что popup виден.
                .shouldHave(text("Thanks for submitting the form")); //Проверяем, что заголовок popup содержит текст "Thanks for submitting the form".

        // Проверяем данные в popup через XPath
        $x("//td[text()='Student Name']/following-sibling::td").shouldHave(text("John Doe"));
        $x("//td[text()='Student Email']/following-sibling::td").shouldHave(text("john.doe@test.com"));
        $x("//td[text()='Gender']/following-sibling::td").shouldHave(text("Male"));
        $x("//td[text()='Mobile']/following-sibling::td").shouldHave(text("1234567890"));
        $x("//td[text()='Date of Birth']/following-sibling::td").shouldHave(text("01 January,1990"));
       //Используем XPath для нахождения ячейки с названием поля (td[text()='...'])
        // и берём следующую соседнюю ячейку (following-sibling::td) с фактическим значением.
       //Проверяем, что данные совпадают с введёнными.
        // Проверка Subjects (гибко: с пробелом или без)

        $x("//td[text()='Subjects']/following-sibling::td")
                .shouldHave(text("Maths"))
                .shouldHave(text("English"));
        //Для Subjects используется две проверки, так как в popup они отображаются через запятую или пробел.

        $x("//td[text()='Hobbies']/following-sibling::td").shouldHave(text("Sports"));
        $x("//td[text()='Picture']/following-sibling::td").shouldHave(text("images.jpg"));
        $x("//td[text()='Address']/following-sibling::td").shouldHave(text("123 Main St"));
        $x("//td[text()='State and City']/following-sibling::td").shouldHave(text("NCR Delhi"));
        //Проверяем все введённые данные.
        // ------------------ Закрываем popup ------------------
        $("#closeLargeModal").click();
        $("#example-modal-sizes-title-lg").shouldNotBe(visible);
        // Кликаем кнопку Close.
        // Проверяем, что popup скрылся после закрытия.
    }
}
