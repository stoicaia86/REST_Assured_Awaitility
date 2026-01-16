package com.hapifyme.api.utils;

import com.github.javafaker.Faker;

import java.util.Locale;
import java.util.Random;

/**
 * Clasă utilitară pentru generarea de date random pentru teste
 */
public class DataGenerator {

    private static final Faker faker = new Faker(new Locale("en-US"));
    private static final Random random = new Random();

    private DataGenerator() {
        // private constructor -> utilitară static
    }

    /**
     * Generează un email unic
     */
    public static String randomEmail() {
        return "test+" + System.currentTimeMillis() + "@hapifyme.com";
    }

    /**
     * Generează un nume random
     */
    public static String firstName() {
        return faker.name().firstName();
    }

    /**
     * Generează un prenume random
     */
    public static String lastName() {
        return faker.name().lastName();
    }

    /**
     * Generează o parolă complexă random
     */
    public static String strongPassword() {
        // combină litere mari, mici, cifre, simboluri
        return faker.internet().password(8, 16, true, true, true);
    }

    /**
     * Generează un username random
     */
    public static String username() {
        return faker.name().username() + random.nextInt(1000);
    }

    /**
     * Generează un text random (poate fi folosit pentru bio, descrieri, etc.)
     */
    public static String randomText(int length) {
        return faker.lorem().characters(length);
    }
}
