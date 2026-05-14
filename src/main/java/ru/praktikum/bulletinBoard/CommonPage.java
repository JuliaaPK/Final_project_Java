package ru.praktikum.bulletinBoard;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.executeJavaScript;

public class CommonPage {

    private final SelenideElement emailField = $(byXpath(".//input[@name = 'email']"));

    private final SelenideElement passwordField = $(byXpath(".//input[@name = 'password']"));

    @Step("Заполнение поля email")
    public void fillEmailField(String email) {
        emailField.setValue(email);
    }

    @Step("Заполнение поля пароль")
    public void fillPasswordField(String password) {
        passwordField.setValue(password);
    }

    @Step("Перемещение в конец страницы")
    public void scrollToTheBottomOfThePage() {
        executeJavaScript("window.scrollTo(0, document.body.scrollHeight)");
    }
}