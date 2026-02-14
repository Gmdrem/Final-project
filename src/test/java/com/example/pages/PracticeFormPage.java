package com.example.pages;
import com.codeborne.selenide.SelenideElement; //Selenide — библиотека для автоматизации браузера
import com.codeborne.selenide.Condition;
import io.qameta.allure.Step; //аннотации для отчётов Allure, чтобы шаги теста красиво отображались
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.*;
import java.io.File; //для загрузки файлов

public class PracticeFormPage {

    @Step("Открыть страницу Practice Form")
    public PracticeFormPage openPage() {
        open("https://demoqa.com/automation-practice-form"); //Открывает страницу
        return this; //Возвращает this страницу.
    }

    // -------- First Name --------

    @Step("Ввести First Name: {value}")
    public PracticeFormPage setFirstName(String value) {
        $("#firstName").setValue(value); //Метод вводит текст и проверяют его наличие.
        return this;
    }
    @Step("Очистить First Name: {value}")
    public PracticeFormPage clearFirstName() {
        $("#firstName").clear();
        return this;
    }

    // -------- Submit --------

    @Step("Отправить форму")
    public PracticeFormPage submitForm() {
        $("#submit").scrollTo().shouldBe(visible, enabled).click(); //Скроллит до кнопки и нажимает
        return this; //Возвращает this для цепочки вызовов
    }

    @Step("Проверить, что ошибка First Name отображается")
    public PracticeFormPage firstNameErrorShouldBeVisible() {
        $("#firstName-error").shouldBe(Condition.visible);
        return this; //проверяет, что на странице отображается сообщение об ошибке для поля First Name
    }

    public PracticeFormPage firstNameShouldBe(String expected) {
        $("#firstName").shouldHave(Condition.value(expected));
        return this; //проверяет, что в поле First Name содержится конкретное значение expected
    }

    public PracticeFormPage firstNameShouldNotContainDigits() {
        $("#firstName").shouldNotHave(Condition.matchText("\\d"));
        return this;//проверяет, что в поле First Name нет цифр
    }

    public PracticeFormPage firstNameShouldNotContainSymbols() {
        $("#firstName").shouldNotHave(
                Condition.matchText("[^a-zA-Zа-яА-Я ]")
        ); //проверяет, что в поле First Name нет символов и специальных знаков
        return this;
    }

    // -------- Last Name --------

    @Step("Ввести Last Name: {value}")
    public PracticeFormPage setLastName(String value) {
        $("#lastName").setValue(value); //Ввод фамилии
        return this;
    }

    @Step("Очистить поле Last Name")
    public PracticeFormPage clearLastName() {
        $("#lastName").clear(); //Очистка фамилии
        return this;
    }

    // -------- Email --------

    @Step("Ввести Email: {value}")
    public PracticeFormPage setEmail(String value) {
        $("#userEmail").setValue(value); //Вводит данные почты
        return this;
    }

    @Step("Очистить поле Email")
    public PracticeFormPage clearEmail() {
        $("#userEmail").clear(); //чищает его от текста, который был введён.
        return this;
    }

    // -------- Gender --------

    @Step("Выбрать пол: Male")
    public PracticeFormPage selectGenderMale() {
        $("#gender-radio-1").parent().click(); //Выбирает мужской пол
        return this;
    }

    @Step("Выбрать пол: Female")
    public PracticeFormPage selectGenderFemale() {
        $("#gender-radio-2").parent().click(); //Выбирает женский пол
        return this;
    }

    @Step("Выбрать пол: Other")
    public PracticeFormPage selectGenderOther() {
        $("#gender-radio-3").parent().click(); //Выбирает остальной пол
        return this;
    }


    // -------- Mobile --------

    @Step("Ввести номер телефона: {value}")
    public PracticeFormPage setMobile(String value) {
        $("#userNumber").setValue(value);
        return this;
    }

    @Step("Очистить поле Mobile")
    public PracticeFormPage clearMobile() {
        $("#userNumber").clear();
        return this;
    }

    // -------- Date of Birth --------

    @Step("Открыть Date Picker")
    public PracticeFormPage openDatePicker() {
        $("#dateOfBirthInput").click();
        return this;
    }

    @Step("Установить дату рождения вручную: {date}")
    // Ввод даты вручную (формат: "dd MMM yyyy", например "10 Jan 2026")
    public PracticeFormPage setDateOfBirthManually(String date) {
        $("#dateOfBirthInput").setValue(date);
        return this;
    }

    @Step("Выбрать дату рождения: {day} {month} {year}")
    // Выбрать день через календарь
    public PracticeFormPage selectDateFromCalendar(int day, String month, String year) {
        openDatePicker();

        // Выбираем год
        $(".react-datepicker__year-select").selectOption(year);

        // Выбираем месяц
        $(".react-datepicker__month-select").selectOption(month);

        // Выбираем день
        $$(".react-datepicker__day").findBy(text(String.valueOf(day))).click();

        return this;
    }

    @Step("Проверить дату рождения: {expected}")
    // Получить текущее значение даты
    public PracticeFormPage dateOfBirthShouldBe(String expected) {
        $("#dateOfBirthInput").shouldHave(value(expected));
        return this;
    }

    @Step("Очистить дату рождения")
    // Очистить дату
    public PracticeFormPage clearDateOfBirth() {
        $("#dateOfBirthInput").clear();
        return this;
    }

    // -------- Subjects --------
    private final SelenideElement subjectsInput = $("#subjectsInput");

    @Step("Ввести Subject: {subject}")
    public PracticeFormPage setSubject(String subject) {
        subjectsInput.shouldBe(visible).click();
        subjectsInput.setValue(subject);
        return this;
    }

    @Step("Выбрать Subject из списка: {value}")
    public PracticeFormPage selectSubjectFromDropdown(String value) {
        $$(".subjects-auto-complete__option")
                .findBy(text(value))
                .shouldBe(visible)
                .click();
        return this;
    }

    @Step("Проверить, что Subject содержит: {value}")
    public PracticeFormPage subjectShouldContain(String value) {
        $$(".subjects-auto-complete__multi-value__label")
                .findBy(text(value))
                .shouldBe(visible);
        return this;
    }

    @Step("Очистить Subjects")
    public PracticeFormPage clearSubjects() {
        subjectsInput.clear();
        return this;
    }


    // -------- Hobbies --------

    @Step("Выбрать Hobby: {hobby}")
    // Выбрать Hobby по имени
    public PracticeFormPage selectHobby(String hobby) {
        switch (hobby.toLowerCase()) {
            case "sports":
                $("#hobbies-checkbox-1").parent().click();
                break;
            case "reading":
                $("#hobbies-checkbox-2").parent().click();
                break;
            case "music":
                $("#hobbies-checkbox-3").parent().click();
                break;
        }
        return this;
    }

    @Step("Снять выбор Hobby: {hobby}")
    // Снять выбор Hobby по имени
    public PracticeFormPage deselectHobby(String hobby) {
        switch (hobby.toLowerCase()) {
            case "sports":
                if ($("#hobbies-checkbox-1").is(selected)) $("#hobbies-checkbox-1").parent().click();
                break;
            case "reading":
                if ($("#hobbies-checkbox-2").is(selected)) $("#hobbies-checkbox-2").parent().click();
                break;
            case "music":
                if ($("#hobbies-checkbox-3").is(selected)) $("#hobbies-checkbox-3").parent().click();
                break;
        }
        return this;
    }

    @Step("Проверить, что Hobby выбран: {hobby}")
    // Проверка, что Hobby выбран
    public PracticeFormPage hobbyShouldBeSelected(String hobby) {
        switch (hobby.toLowerCase()) {
            case "sports":
                $("#hobbies-checkbox-1").shouldBe(selected);
                break;
            case "reading":
                $("#hobbies-checkbox-2").shouldBe(selected);
                break;
            case "music":
                $("#hobbies-checkbox-3").shouldBe(selected);
                break;
        }
        return this;
    }
    @Step("Проверить, что Hobby НЕ выбран: {hobby}")
    // Проверка, что Hobby не выбран
    public PracticeFormPage hobbyShouldNotBeSelected(String hobby) {
        switch (hobby.toLowerCase()) {
            case "sports":
                $("#hobbies-checkbox-1").shouldNotBe(selected);
                break;
            case "reading":
                $("#hobbies-checkbox-2").shouldNotBe(selected);
                break;
            case "music":
                $("#hobbies-checkbox-3").shouldNotBe(selected);
                break;
        }
        return this;
    }


    // -------- Address --------

    @Step("Ввести Current Address: {value}")
    public PracticeFormPage setCurrentAddress(String value) {
        $("#currentAddress").setValue(value);
        return this;
    }

    @Step("Очистить поле Current Address")
    public PracticeFormPage clearCurrentAddress() {
        $("#currentAddress").clear();
        return this;
    }

    // -------- State & City --------

    @Step("Выбрать State: {state}")
    // Выбор State из выпадающего списка
    public PracticeFormPage selectState(String state) {
        $("#state").scrollTo().click(); // открываем выпадающий список
        $("#react-select-3-input").setValue(state).pressEnter(); // вводим название и выбираем
        return this;
    }

    @Step("Выбрать City: {city}")
    // Выбор City из выпадающего списка
    public PracticeFormPage selectCity(String city) {
        $("#city").scrollTo().click(); // открываем выпадающий список
        $("#react-select-4-input").setValue(city).pressEnter(); // вводим название и выбираем
        return this;
    }

    @Step("Очистить State и City (перезагрузка страницы)")
    // Очистка State и City (например, для теста пустых полей)
    public PracticeFormPage clearStateAndCity() {
        // Для React Select нельзя "clear" стандартным методом, поэтому можно выбрать пустое или перезапустить страницу
        open("https://demoqa.com/automation-practice-form");
        return this;
    }

    // -------- Picture --------

    @Step("Загрузить изображение: {filePath}")
    // Загрузка картинки по пути
    public PracticeFormPage uploadPicture(String filePath) {
        File file = new File(filePath);
        $("#uploadPicture").uploadFile(file);
        return this;
    }
    @Step("Очистить загруженное изображение")
    // Очистка поля Picture (например, для повторной загрузки)
    public PracticeFormPage clearPicture() {
        // В React Input type="file" нельзя очистить через setValue(""), поэтому используем JS
        executeJavaScript("document.getElementById('uploadPicture').value=''");
        return this;
    }

    @Step("Загрузить изображение (File)")
    public PracticeFormPage uploadPicture(File file) {
        $("#uploadPicture").uploadFile(file);
        return this;
    }

    // Внутри PracticeFormPage
    public PracticeFormPage setDateOfBirth(String date) {
        // Прямое заполнение input, минуя календарь
        $("#dateOfBirthInput").setValue(date);
        return this;
    }
    @Step("Проверить значение Current Address: {expected}")
    public PracticeFormPage currentAddressShouldBe(String expected) {
        $("#currentAddress").shouldHave(value(expected));
        return this;
    }

    @Step("Проверить что Current Address пустой")
    public PracticeFormPage currentAddressShouldBeEmpty() {
        $("#currentAddress").shouldBe(empty);
        return this;
    }


}
