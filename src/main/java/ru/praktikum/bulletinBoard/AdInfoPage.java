package ru.praktikum.bulletinBoard;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;

public class AdInfoPage {

    private final SelenideElement adDeleteButton = $(byXpath(".//button[text() = 'Удалить']"));

    private final SelenideElement editButton = $(byXpath(".//button[text() = 'Редактировать объявление']"));

    @Step("Нажатие на кнопку Удалить в окне объявления")
    public void clickOnAdDeleteButton() {
        adDeleteButton.click();
    }

    @Step("Нажатие на кнопку Редактировать объявление в окне объявления")
    public void clickOnEditButton() {
        editButton.click();
    }
}