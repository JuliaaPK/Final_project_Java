package ru.praktikum.actions;

import io.qameta.allure.Step;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import ru.praktikum.requests.RequestsApi;
import ru.praktikum.user.User;

import java.util.Map;
import java.util.Random;

public class Actions {

    @Step("Генерация названия объявления")
    public static String generateName() {
        Random randomInt = new Random();
        return String.format("Новое Объявление %s", randomInt.nextInt(1000));
    }

    @Step("Генерация описания объявления")
    public static String generateDescription() {
        return "Тест";
    }

    @Step("Создание объявления")
    public static void createAd(User user, Map<String, String> ad) {
        String token = getAccessToken(user);
        RequestsApi.createAd(token, ad);
    }

    @Step("Получение токена пользователя")
    public static String getAccessToken(User user) {
        Response response = RequestsApi.userAuthorization(user);
        JsonPath jsonPath = response.jsonPath();
        return jsonPath.getString("token.access_token");
    }

    @Step("Регистрация пользователя")
    public static void userRegistration(User user) {
        RequestsApi.userRegistration(user);
    }
}