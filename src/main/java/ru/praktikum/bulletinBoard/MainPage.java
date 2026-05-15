package ru.praktikum.bulletinBoard;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.attribute;
import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;

public class MainPage extends CommonPage {
    private final SelenideElement loginOrRegistrationButton = $(byXpath(".//button[text() = 'Вход и регистрация']"));

    private final SelenideElement postAnAdButton = $(byXpath(".//button[text() = 'Разместить объявление']"));

    private final SelenideElement logOutButton = $(byXpath(".//button[text() = 'Выйти']"));

    private final SelenideElement nextPage = $(byXpath(".//button[@class='arrowButton arrowButton--right undefined']"));

    @Step("Получение кнопки Выйти")
    public SelenideElement getLogOutButton() {
        return logOutButton;
    }

    @Step("Нажатие на кнопку Вход и регистрация")
    public void clickLoginOrRegistrationButton() {
        loginOrRegistrationButton.click();
    }

    @Step("Нажатие на кнопку Разместить объявление")
    public void clickOnPostAnAdButton() {
        postAnAdButton.click();
    }

    @Step("Получение созданного объявления")
    public SelenideElement tryToFindElementByName(String text) {
        String locator = String.format(
                ".//div[@class = 'about']/h2[text() = '%s']/../../..",
                text
        );

        SelenideElement ad = $(byXpath(locator));

        if (ad.exists()) {
            return ad;
        }

        while (!nextPage.has(attribute("disabled"))) {
            nextPage.click();

            if (ad.exists()) {
                return ad;
            }
        }

        return ad;
    }
}