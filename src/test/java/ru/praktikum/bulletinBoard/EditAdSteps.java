package ru.praktikum.bulletinBoard;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Step;
import ru.praktikum.actions.Actions;
import ru.praktikum.ad.AdCreator;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class EditAdSteps {
    CommonTest commonTest;
    LoginPage loginPage;
    AdInfoPage adInfoPage;
    MainPage mainPage;
    PostAnAdPage postAnAdPage;
    EditAdPage editAdPage;
    Map<String, String> ad = AdCreator.createAd();
    String newName;

    public EditAdSteps(CommonTest commonTest) {
        this.commonTest = commonTest;
    }

    @Step("Авторизация пользователя")
    @Given("the user is authorized")
    public void userLogIn() {
        mainPage = new MainPage();
        loginPage = new LoginPage();
        postAnAdPage = new PostAnAdPage();
        adInfoPage = new AdInfoPage();
        editAdPage = new EditAdPage();
        Actions.userRegistration(commonTest.user);
        mainPage.clickLoginOrRegistrationButton();
        loginPage.fillFullLoginForm(commonTest.user.getEmail(), commonTest.user.getPassword());
        loginPage.clickOnSignInButton();
    }

    @Step("Создание объявления")
    @And("the ad is created")
    public void createAd() {
        Actions.createAd(commonTest.user, ad);
    }

    @Step("Изменение названия объявления")
    @When("the user edit name of ad and save changes")
    public void editAd() {
        newName = Actions.generateName();
        Selenide.refresh();
        SelenideElement oldAd = mainPage.tryToFindElementByName(ad.get("name")).shouldBe(Condition.visible);
        oldAd.click();
        adInfoPage.clickOnEditButton();
        postAnAdPage.fillAdNameField(newName);
        editAdPage.scrollToTheBottomOfThePage();
        editAdPage.clickOnSaveChangesButton();
    }

    @Step("Проверка успешного обновления названия объявления")
    @Then("updated name of ad appears on the main page")
    public void updatedAdIsOnTheMainPage() {
        SelenideElement updatedAd = mainPage.tryToFindElementByName(newName);
        boolean isPresent = updatedAd.shouldBe(Condition.visible).exists();

        if (isPresent) {
            updatedAd.click();
            adInfoPage.clickOnAdDeleteButton();
        }

        assertTrue(isPresent);
    }
}