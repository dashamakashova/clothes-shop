package ru.dvmakashova.config;

import com.zaxxer.hikari.HikariDataSource;
import ru.dvmakashova.repository.GarmentRepository;
import ru.dvmakashova.repository.jdbc.JdbcGarmentRepository;
import ru.dvmakashova.service.GarmentService;
import ru.dvmakashova.service.GarmentValidator;
import ru.dvmakashova.service.impl.GarmentServiceImpl;

/** Создаёт общие компоненты консольного и веб-приложения. */
public final class ShopContext implements AutoCloseable {

    private final HikariDataSource dataSource;
    private final GarmentService service;

    private ShopContext(HikariDataSource dataSource, GarmentService service) {
        this.dataSource = dataSource;
        this.service = service;
    }

    public static ShopContext create() {
        HikariDataSource dataSource = new DatabaseConfig().createDataSource();
        try {
            new DatabaseMigration().migrate(dataSource);
            GarmentRepository repository = new JdbcGarmentRepository(dataSource);
            GarmentService service = new GarmentServiceImpl(repository, new GarmentValidator());
            return new ShopContext(dataSource, service);
        } catch (RuntimeException e) {
            dataSource.close();
            throw e;
        }
    }

    public GarmentService getService() {
        return service;
    }

    @Override
    public void close() {
        dataSource.close();
    }
}
