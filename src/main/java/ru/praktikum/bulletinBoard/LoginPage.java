package ru.praktikum.bulletinBoard;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;

public class LoginPage extends MainPage {

    private final SelenideElement signInButton = $(byXpath(".//button[text() = 'Войти']"));

    private final SelenideElement noAccountButton = $(By.xpath(".//button[text() = 'Нет аккаунта']"));

    @Step("Нажатие на кнопку Войти")
    public void clickOnSignInButton() {
        signInButton.click();
    }

    @Step("Нажатие на кнопку Нет аккаунта")
    public void clickOnNoAccountButton() {
        noAccountButton.click();
    }

    @Step("Заполнение формы логина")
    public void fillFullLoginForm(String email, String password) {
        fillEmailField(email);
        fillPasswordField(password);
    }
}