package ru.praktikum.ad;

import ru.praktikum.actions.Actions;

import java.util.HashMap;
import java.util.Map;

public class AdCreator {
    public static Map<String, String> createAd() {
        Map<String, String> result = new HashMap<>();
        result.put("name", Actions.generateName());
        result.put("category", "Авто");
        result.put("condition", "Новый");
        result.put("city", "Москва");
        result.put("description", Actions.generateDescription());
        result.put("price", "0");

        return result;
    }
}