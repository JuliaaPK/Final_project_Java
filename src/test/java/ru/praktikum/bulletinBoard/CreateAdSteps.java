package ru.praktikum.bulletinBoard;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Step;
import ru.praktikum.actions.Actions;
import ru.praktikum.ad.AdCreator;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class CreateAdSteps {
    CommonTest commonTest;
    LoginPage loginPage;
    AdInfoPage adInfoPage;
    String nameOfAd;

    MainPage mainPage;
    PostAnAdPage postAnAdPage;


    public CreateAdSteps(CommonTest commonTest) {
        this.commonTest = commonTest;
    }

    @Step("Авторизация пользователя")
    @Given("the user is logged in")
    public void userLogIn() {
        mainPage = new MainPage();
        loginPage = new LoginPage();
        postAnAdPage = new PostAnAdPage();
        adInfoPage = new AdInfoPage();
        Actions.userRegistration(commonTest.user);
        mainPage.clickLoginOrRegistrationButton();
        loginPage.fillFullLoginForm(commonTest.user.getEmail(), commonTest.user.getPassword());
        loginPage.clickOnSignInButton();
    }

    @Step("Открытие страницы создания объявления")
    @And("the ad creation page is opened")
    public void openAdCreationPage() {
        mainPage.clickOnPostAnAdButton();
    }

    @Step("Создание объявления")
    @When("the user fill the name filed and click on post button")
    public void adCreation() {
        nameOfAd = AdCreator.createAd().get("name");
        postAnAdPage.fillAdNameField(nameOfAd);
        postAnAdPage.scrollToTheBottomOfThePage();
        postAnAdPage.clickOnPostButton();
    }

    @Step("Проверка успешного создания объявления")
    @Then("the name of ad appears on the main page")
    public void adIsOnTheMainPage() {
        SelenideElement ad = mainPage.tryToFindElementByName(nameOfAd);
        boolean isPresent = ad.shouldBe(Condition.visible).exists();

        if (isPresent) {
            ad.click();
            adInfoPage.clickOnAdDeleteButton();
        }

        assertTrue(isPresent);
    }
}