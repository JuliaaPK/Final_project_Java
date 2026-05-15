package ru.praktikum.bulletinBoard;

import com.codeborne.selenide.WebDriverRunner;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.restassured.RestAssured;
import ru.praktikum.user.User;
import ru.praktikum.user.UserCreator;

import static com.codeborne.selenide.Selenide.open;

public class CommonTest {
    User user;

    @Before
    public void setUp() {
        RestAssured.baseURI = Urls.BASE_URL;
        open(Urls.BASE_URL);
        user = UserCreator.createUser();
    }

    @After
    public void tearDown() {
        WebDriverRunner.closeWebDriver();
    }
}