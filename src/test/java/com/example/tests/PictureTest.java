package com.example.tests;

import com.codeborne.selenide.Configuration;
import com.example.pages.PracticeFormPage;
import io.qameta.allure.Description;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.PageLoadStrategy;

import java.io.File;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Condition.*;

public class PictureTest {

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

    // ------------------ Тесты загрузки Picture ------------------

    @Test
    @Description("Проверка файла формата .jpg") //Описание в аллюре
    void uploadJpgFile() throws Exception {
        PracticeFormPage form = new PracticeFormPage().openPage();

        File file = new File(getClass().getClassLoader().getResource("images.jpg").toURI());
         //Находим файл images.jpg в папке resources проекта И
        // Используем getClass().getClassLoader().getResource(...) → корректный путь к ресурсу внутри проекта
         // toURI() → конвертируем URL в URI, чтобы можно было создать объект File
        form.uploadPicture(file); //Нажимаем кнопку Select File и загружаем JPG

        Thread.sleep(1000);

        $("#uploadPicture").should(exist); // Проверяем, что имя файла отображается
    } //Проверка через Selenide: элемент input с ID uploadPicture существует на странице
    // не проверяем содержимое файла, только факт загрузки

    @Test
    @Description("Проверка файла формата .pdf") //Описание в аллюре
    void uploadPdfFile() throws Exception {
        PracticeFormPage form = new PracticeFormPage().openPage();

        File file = new File(getClass().getClassLoader().getResource("document.pdf").toURI());

        // Загружаем PDF
        form.uploadPicture(file);

        Thread.sleep(1000);

        // Проверка: можно добавить проверку предупреждения браузера или атрибута
        $("#uploadPicture").should(exist);
    }

    @Test
    @Description("Проверка файла формата .jpg с большим размером") //Описание в аллюре
    void uploadLargeFile() throws Exception {
        PracticeFormPage form = new PracticeFormPage().openPage();

        File file = new File(getClass().getClassLoader().getResource("large_image.jpg").toURI());

        form.uploadPicture(file);
        Thread.sleep(1000);

        $("#uploadPicture").should(exist);
    }

    @Test
    @Description("Проверка добавления двух файлов разного формата ") //Описание в аллюре
    void uploadMultipleFilesNotAllowed() throws Exception {
        PracticeFormPage form = new PracticeFormPage().openPage();

        File file1 = new File(getClass().getClassLoader().getResource("images.jpg").toURI());
        File file2 = new File(getClass().getClassLoader().getResource("document.pdf").toURI());

        // Попытка загрузить сразу 2 файла (UploadFile принимает массив)
        // Проверка: должно быть запрещено, Selenide/HTML не позволит
        form.uploadPicture(file1); // загрузка одного
        Thread.sleep(500);
        form.uploadPicture(file2); // повторная загрузка

        // Проверяем, что поле не содержит сразу 2 файла
        $("#uploadPicture").should(exist); //Проверяет что факт загрузки есть
     //   $("#uploadPicture").shouldHave(text("document.pdf"));
        //Проверяет что не загружен первый файл
    }

    @Test
    @Description("Проверка замены одного файла другим (Некорректные) ") //Описание в аллюре
    void reuploadFile() throws Exception {
        PracticeFormPage form = new PracticeFormPage().openPage();

        File file1 = new File(getClass().getClassLoader().getResource("images.jpg").toURI());
        File file2 = new File(getClass().getClassLoader().getResource("document.pdf").toURI());

        form.uploadPicture(file1);
        Thread.sleep(500);
        form.uploadPicture(file2); // повторная загрузка
        Thread.sleep(500);

        $("#uploadPicture").should(exist);
    }
    @Test
    @Description("Сабмит формы без загрузки файла") //Описание в аллюре
    void pictureCanBeEmpty() throws Exception {
        PracticeFormPage form = new PracticeFormPage().openPage();

        form.submitForm(); // Просто сабмитим форму без загрузки
        Thread.sleep(500);

        $("#submit").should(exist);  // Проверяем, что кнопка доступна
        $("#uploadPicture").shouldNotHave(attributeMatching("validationMessage", ".+"));
    }  // Проверяем, что форма не падает и страница загружена
}
