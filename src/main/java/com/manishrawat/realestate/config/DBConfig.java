package com.manishrawat.realestate.config;

/** Reads local database settings from the process environment. */
public final class DBConfig {
    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/real_estate_db?useSSL=false&serverTimezone=UTC";

    private DBConfig() {
    }

    public static final String URL = setting("REAL_ESTATE_DB_URL", DEFAULT_URL);
    public static final String USER = setting("REAL_ESTATE_DB_USER", "root");
    public static final String PASSWORD = setting("REAL_ESTATE_DB_PASSWORD", "");

    private static String setting(String name, String fallback) {
        String value = System.getenv(name);
        return value == null || value.isBlank() ? fallback : value;
    }
}
