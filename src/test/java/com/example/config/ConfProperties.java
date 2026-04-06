package com.example.config;

import java.io.InputStream;
import java.util.Properties;

public final class ConfProperties {

    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream inputStream =
                     ConfProperties.class.getClassLoader().getResourceAsStream("conf.properties")) {

            if (inputStream == null) {
                throw new RuntimeException("Не найден conf.properties в resources");
            }

            PROPERTIES.load(inputStream);
        } catch (Exception e) {
            throw new RuntimeException("Ошибка загрузки conf.properties", e);
        }
    }

    private ConfProperties() {
    }

    public static String getProperty(String key) {
        return PROPERTIES.getProperty(key);
    }
}