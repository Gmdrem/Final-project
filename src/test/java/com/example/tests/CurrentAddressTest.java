package com.example.tests; //Указывает, что класс лежит в пакете tests

import com.codeborne.selenide.Configuration; //Конфигурация Selenide (браузер, таймауты и т.д.)
import com.example.pages.PracticeFormPage; //Подключение Page Object
import io.qameta.allure.junit5.AllureJunit5; //Интеграция Allure с JUnit 5
import org.junit.jupiter.api.extension.ExtendWith; //Подключаем Allure к JUnit
import org.junit.jupiter.api.BeforeAll; //Аннотация @BeforeAll
import org.junit.jupiter.api.Test; //Аннотация @Test
import io.qameta.allure.Severity;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.Description;
import io.qameta.allure.SeverityLevel;
import org.openqa.selenium.PageLoadStrategy; //Настройки браузера Chrome
import org.openqa.selenium.chrome.ChromeOptions; //Настройки браузера Chrome
import io.qameta.allure.selenide.AllureSelenide; //Класс-слушатель (listener), который связывает Selenide с Allure.
import static com.codeborne.selenide.logevents.SelenideLogger.addListener; //статический импорт метода addListener из класса SelenideLogger.

import static com.codeborne.selenide.Selenide.$; //Статические импорты → короткий и читаемый код
import static com.codeborne.selenide.Condition.*; //Статические импорты → короткий и читаемый код

@Epic("Practice Form")
@Feature("Current Address field")
@ExtendWith(AllureJunit5.class) //Подключает Allure к JUnit
public class CurrentAddressTest {

    @BeforeAll //настройка окружения
    static void setup() {
        ChromeOptions options = new ChromeOptions(); //это класс Selenium, передающий параметры браузеру Chrome
        options.setPageLoadStrategy(PageLoadStrategy.EAGER); //Конфигурация Selenide, EAGER ждет:  загрузку HTML
        Configuration.browser = "chrome"; //Браузер
        Configuration.browserSize = "1920x1080"; //Разрешение
        Configuration.browserCapabilities = options;
        Configuration.timeout = 10000; //Таймаут ожидания 10 секунд
        Configuration.fastSetValue = false;   // медленный ввод для наглядности

        addListener("AllureSelenide", new AllureSelenide()
                .screenshots(true)
                .savePageSource(true));
    }

    // ------------------ ВАЛИДНЫЕ ЗАПОЛНЕНИЯ ------------------
    @Test
    @Story("Ввод латиницы") //Наименование сценария
    @Severity(SeverityLevel.CRITICAL) //Приоритет бага
    @Description("Проверка ввода латинских символов в поле Current Address") //Описание в аллюре
    void currentAddressLatin() throws InterruptedException {
        PracticeFormPage form = new PracticeFormPage().openPage(); //Создаём Page Object и Открываем страницу

        form.setCurrentAddress("123 Main Street"); //Ввод значения
        Thread.sleep(1000);
        form.submitForm(); //Отправка формы
        Thread.sleep(1000);

        $("#currentAddress").shouldHave(value("123 Main Street")); //Проверка результата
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
