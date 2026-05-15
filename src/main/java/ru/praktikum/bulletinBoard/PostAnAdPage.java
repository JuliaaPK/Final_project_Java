package ru.praktikum.bulletinBoard;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;

public class PostAnAdPage extends MainPage {

    private final SelenideElement adNameField = $(byXpath(".//input[@name = 'name']"));

    private final SelenideElement postButton = $(byXpath(".//button[text() = 'Опубликовать']"));

    @Step("Заполнение поля Название объявления")
    public void fillAdNameField(String name) {
        adNameField.setValue(name);
    }

    @Step("Нажатие на кнопку Опубликовать")
    public void clickOnPostButton() {
        postButton.click();
    }
}