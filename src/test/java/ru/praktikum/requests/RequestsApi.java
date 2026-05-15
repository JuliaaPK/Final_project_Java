package ru.praktikum.requests;

import io.qameta.allure.Step;
import io.restassured.builder.MultiPartSpecBuilder;
import io.restassured.response.Response;
import io.restassured.specification.MultiPartSpecification;
import io.restassured.specification.RequestSpecification;
import ru.praktikum.bulletinBoard.Urls;
import ru.praktikum.user.User;

import java.nio.charset.StandardCharsets;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class RequestsApi {

    @Step("Регистрация пользователя /requestApi")
    public static void userRegistration(User user) {
        given()
                .contentType("application/json")
                .body(user)
                .when()
                .post(Urls.USER_REGISTRATION_ENDPOINT)
                .then()
                .extract()
                .response();
    }

    @Step("Авторизация пользователя /requestApi")
    public static Response userAuthorization(User user) {
        return given()
                .contentType("application/json")
                .body(user)
                .when()
                .post(Urls.USER_AUTHORIZATION_ENDPOINT)
                .then()
                .extract()
                .response();

    }

    @Step("Создание заказа /requestApi")
    public static void createAd(String token, Map<String, String> ad) {
        RequestSpecification request = given()
                .contentType("multipart/form-data");

        for (Map.Entry<String, String> e : ad.entrySet()) {
            MultiPartSpecification field = new MultiPartSpecBuilder(e.getValue())
                    .controlName(e.getKey())
                    .charset(StandardCharsets.UTF_8)
                    .build();

            request = request.multiPart(field);
        }

        request
                .header("Authorization", "Bearer " + token)
                .when()
                .post(Urls.CREATE_AD_ENDPOINT)
                .then()
                .extract()
                .response();
    }
}