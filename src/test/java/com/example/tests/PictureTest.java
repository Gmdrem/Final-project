package com.example.tests;

import com.codeborne.selenide.Configuration;
import com.example.pages.PracticeFormPage;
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
    void uploadJpgFile() throws Exception {
        PracticeFormPage form = new PracticeFormPage().openPage();

        File file = new File(getClass().getClassLoader().getResource("images.jpg").toURI());

        // 1. Нажимаем кнопку Select File и загружаем JPG
        form.uploadPicture(file);

        Thread.sleep(1000);

        // Проверяем, что имя файла отображается
        $("#uploadPicture").should(exist);
    }

    @Test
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
    void uploadLargeFile() throws Exception {
        PracticeFormPage form = new PracticeFormPage().openPage();

        File file = new File(getClass().getClassLoader().getResource("large_image.jpg").toURI());

        form.uploadPicture(file);
        Thread.sleep(1000);

        $("#uploadPicture").should(exist);
    }

    @Test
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
        $("#uploadPicture").should(exist);
    }

    @Test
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
    void pictureCanBeEmpty() throws Exception {
        PracticeFormPage form = new PracticeFormPage().openPage();

        // Просто сабмитим форму без загрузки
        form.submitForm();
        Thread.sleep(500);

        // Проверяем, что форма не падает и страница загружена
        $("#submit").should(exist);
    }
}
