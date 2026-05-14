package ru.praktikum.user;

import java.util.Random;

public class UserCreator {

    public static User createUser() {
        return new User(generateEmail(), generatePassword());
    }

    public static String generateEmail() {
        Random rnd = new Random();
        return String.format("testregreg%s@yandex.ru", rnd.nextInt(10000));
    }

    public static String generatePassword() {
        Random rnd = new Random();
        return String.format("%s", rnd.nextInt(9999) + 100000);
    }
}