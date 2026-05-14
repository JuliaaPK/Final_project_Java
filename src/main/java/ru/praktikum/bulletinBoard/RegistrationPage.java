package ru.praktikum.bulletinBoard;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;

public class RegistrationPage extends MainPage {

    private final SelenideElement createAccountButton = $(byXpath(".//button[text() = 'Создать аккаунт']"));

    private final SelenideElement repeatePasswordField = $(byXpath(".//input[@name = 'submitPassword']"));

    private final SelenideElement emailFieldErrorText = $(byXpath(".//span[text() = 'Ошибка']"));

    @Step("Заполнение поля Повторить пароль")
    public void fillRepeatedPasswordField(String password) {
        repeatePasswordField.setValue(password);
    }

    @Step("Нажатие на кнопку Создать аккаунт")
    public void clickOnCreateAccountButton() {
        createAccountButton.click();
    }

    @Step("Получение текста Ошибки поля email")
    public String getEmailFieldErrorText() {
        return emailFieldErrorText.text();
    }

    @Step("Заполнение формы регистрации")
    public void fillFullRegistrationForm(String email, String password) {
        fillEmailField(email);
        fillPasswordField(password);
        fillRepeatedPasswordField(password);
    }
}