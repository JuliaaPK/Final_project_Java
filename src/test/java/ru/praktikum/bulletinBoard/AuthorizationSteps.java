package ru.praktikum.bulletinBoard;

import com.codeborne.selenide.Condition;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Step;
import ru.praktikum.requests.RequestsApi;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class AuthorizationSteps {
    CommonTest commonTest;
    MainPage mainPage;
    LoginPage loginPage;
    RegistrationPage registrationPage;

    public AuthorizationSteps(CommonTest commonTest) {
        this.commonTest = commonTest;
    }

    @Step("Открытие формы авторизации")
    @Given("Authorization form is opened")
    public void openAuthorizationForm() {
        mainPage = new MainPage();
        loginPage = new LoginPage();
        registrationPage = new RegistrationPage();
        mainPage.clickLoginOrRegistrationButton();
    }

    @Step("Заполнение формы авторизации")
    @When("the user enters correct email and password in authorization form")
    public void enterEmailAndPasswordInTheFields() {
        RequestsApi.userRegistration(commonTest.user);
        loginPage.fillFullLoginForm(commonTest.user.getEmail(), commonTest.user.getPassword());
        loginPage.clickOnSignInButton();
    }

    @Step("Проверка успешной авторизации")
    @Then("the button \"Выйти\" is visible on the main page after authorization")
    public void assertVisibilityOfButtonLogOut() {
        boolean isLogOutButtonPresent = mainPage.getLogOutButton().shouldBe(Condition.visible).exists();

        assertTrue(isLogOutButtonPresent);
    }
}