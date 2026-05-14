package ru.praktikum.bulletinBoard;

import com.codeborne.selenide.Condition;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Step;
import ru.praktikum.actions.Actions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegistrationSteps {
    CommonTest commonTest;

    MainPage mainPage;
    LoginPage loginPage;
    RegistrationPage registrationPage;

    public RegistrationSteps(CommonTest commonTest) {
        this.commonTest = commonTest;
    }

    @Step("Открытие формы регистрации")
    @Given("Registration form is opened")
    public void openRegistrationForm() {
        mainPage = new MainPage();
        loginPage = new LoginPage();
        registrationPage = new RegistrationPage();
        mainPage.clickLoginOrRegistrationButton();
        loginPage.clickOnNoAccountButton();
    }

    @Step("Ввод email и пароль")
    @When("the user enters correct email and password")
    public void enterEmailAndPasswordInTheFields() {
        registrationPage.fillFullRegistrationForm(commonTest.user.getEmail(), commonTest.user.getPassword());
        registrationPage.clickOnCreateAccountButton();
    }

    @Step("Проверка успешной регистрации пользователя")
    @Then("the button \"Выйти\" is visible on the main page")
    public void assertVisibilityOfButtonLogOut() {
        boolean isLogOutButtonPresent = mainPage.getLogOutButton().shouldBe(Condition.visible).exists();

        assertTrue(isLogOutButtonPresent);
    }

    @Step("Пользователь регистрируется уже с существующими email и password")
    @When("the user enters an existing email and password into the registration form")
    public void enterExistingEmailAndPasswordInTheFields() {
        Actions.userRegistration(commonTest.user);
        registrationPage.fillFullRegistrationForm(commonTest.user.getEmail(), commonTest.user.getPassword());
        registrationPage.clickOnCreateAccountButton();
    }

    @Step("Проверка появления ошибки при повторной регистрации существующего пользователя")
    @Then("below the email field appears text {string}")
    public void assertVisibilityOfTextBelowEmailFiled(String belowEmailFiled) {
        String actual = registrationPage.getEmailFieldErrorText();

        assertEquals(belowEmailFiled, actual);
    }
}