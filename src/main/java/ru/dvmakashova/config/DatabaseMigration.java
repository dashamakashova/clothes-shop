package ru.dvmakashova.config;

import org.flywaydb.core.Flyway;
import ru.dvmakashova.ex.DatabaseException;

import javax.sql.DataSource;

public class DatabaseMigration {

    private static final String MIGRATIONS_LOCATION = "classpath:db/migration";

    public void migrate(DataSource dataSource) {
        try {
            Flyway.configure()
                    .dataSource(dataSource)
                    .locations(MIGRATIONS_LOCATION)
                    .load()
                    .migrate();
        } catch (RuntimeException e) {
            throw new DatabaseException("Не удалось выполнить миграции базы данных", e);
        }
    }
}
