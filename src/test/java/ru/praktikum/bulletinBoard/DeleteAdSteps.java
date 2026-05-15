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

public class DeleteAdSteps {

    CommonTest commonTest;
    LoginPage loginPage;
    AdInfoPage adInfoPage;
    MainPage mainPage;
    PostAnAdPage postAnAdPage;
    EditAdPage editAdPage;
    Map<String, String> ad = AdCreator.createAd();
    SelenideElement card;


    public DeleteAdSteps(CommonTest commonTest) {
        this.commonTest = commonTest;
    }

    @Step("Авторизация пользователя")
    @Given("user authorized")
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
    @And("ad is created")
    public void createAd() {
        Actions.createAd(commonTest.user, ad);
    }

    @Step("Открытие карточки объявления")
    @And("Ad card is opened")
    public void openAdCard() {
        Selenide.refresh();
        card = mainPage.tryToFindElementByName(ad.get("name"));
        boolean isExists = card.shouldBe(Condition.visible).exists();

        if (isExists) {
            card.click();
        }
    }

    @Step("Удаление объявления")
    @When("the user clicks the delete button")
    public void deleteAd() {
        adInfoPage.clickOnAdDeleteButton();
    }

    @Step("Проверка успешного удаления объявления")
    @Then("card is not on the main page")
    public void updatedAdIsOnTheMainPage() {
        Selenide.refresh();
        card = mainPage.tryToFindElementByName(ad.get("name"));

        assertTrue(!card.exists());
    }
}