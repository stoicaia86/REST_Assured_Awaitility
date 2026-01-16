package com.hapifyme.api.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Clasă utilitară pentru citirea proprietăților din config.properties
 * Singleton static, poate fi folosit oriunde în test.
 */
public class ConfigManager {

    private static final Properties properties = new Properties();

    static {
        try (InputStream input = ConfigManager.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (input == null) {
                throw new RuntimeException("Nu s-a găsit config.properties în resources");
            }

            properties.load(input);

        } catch (IOException e) {
            throw new RuntimeException("Eroare la încărcarea config.properties", e);
        }
    }

    /**
     * Returnează valoarea unei proprietăți după cheie
     *
     * @param key cheia proprietății
     * @return valoarea ca String
     */
    public static String get(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Proprietatea '" + key + "' nu există în config.properties");
        }
        return value;
    }

    /**
     * Returnează valoarea unei proprietăți ca int
     *
     * @param key cheia proprietății
     * @return valoarea convertită la int
     */
    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }
}
