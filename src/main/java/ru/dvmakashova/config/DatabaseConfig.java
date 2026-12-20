package ru.dvmakashova.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import ru.dvmakashova.ex.DatabaseException;

public class DatabaseConfig {

    private static final String URL_VARIABLE = "DB_URL";
    private static final String USERNAME_VARIABLE = "DB_USERNAME";
    private static final String PASSWORD_VARIABLE = "DB_PASSWORD";

    private static final String DEFAULT_URL = "jdbc:postgresql://localhost:5433/clothes_shop";
    private static final String DEFAULT_USERNAME = "clothes_user";
    private static final String DEFAULT_PASSWORD = "clothes_password";

    private static final int MAX_POOL_SIZE = 5;
    private static final long CONNECTION_TIMEOUT_MS = 5000;

    public HikariDataSource createDataSource() {
        HikariConfig config = new HikariConfig();
        config.setDriverClassName("org.postgresql.Driver");
        config.setJdbcUrl(readVariable(URL_VARIABLE, DEFAULT_URL));
        config.setUsername(readVariable(USERNAME_VARIABLE, DEFAULT_USERNAME));
        config.setPassword(readVariable(PASSWORD_VARIABLE, DEFAULT_PASSWORD));
        config.setMaximumPoolSize(MAX_POOL_SIZE);
        config.setConnectionTimeout(CONNECTION_TIMEOUT_MS);
        try {
            return new HikariDataSource(config);
        } catch (RuntimeException e) {
            throw new DatabaseException("Не удалось подключиться к базе данных ("
                    + config.getJdbcUrl() + "). Запущен ли PostgreSQL?", e);
        }
    }

    private String readVariable(String name, String defaultValue) {
        String value = System.getenv(name);
        return value == null || value.isBlank() ? defaultValue : value;
    }
}
