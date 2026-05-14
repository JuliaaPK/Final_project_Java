package ru.praktikum.bulletinBoard;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;

public class EditAdPage extends MainPage {

    private final SelenideElement saveChangesButton = $(byXpath(".//button[text() = 'Сохранить изменения']"));

    @Step("Нажатие на кнопку Сохранить изменения в окне редактирования объявления")
    public void clickOnSaveChangesButton() {
        saveChangesButton.click();
    }
}