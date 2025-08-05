package utils;

import com.github.javafaker.Faker;

public class DataGenerator {
    private static final Faker faker = new Faker();
    private static final String username = faker.name().username().replaceAll("\\W", "") + faker.number().digits(2);
    private static final String password = faker.internet().password(8, 12);

    public static String getUsername() {
        return username;
    }

    public static String getPassword() {
        return password;
    }
}