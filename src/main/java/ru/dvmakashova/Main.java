package ru.dvmakashova;

import ru.dvmakashova.config.DatabaseConfig;
import ru.dvmakashova.config.DatabaseMigration;
import ru.dvmakashova.ex.DatabaseException;
import ru.dvmakashova.repository.GarmentRepository;
import ru.dvmakashova.repository.jdbc.JdbcGarmentRepository;
import ru.dvmakashova.service.GarmentService;
import ru.dvmakashova.service.GarmentValidator;
import ru.dvmakashova.service.impl.GarmentServiceImpl;
import ru.dvmakashova.ui.ConsoleHelper;
import ru.dvmakashova.ui.ConsoleUI;
import ru.dvmakashova.ui.command.CommandFactory;

import javax.sql.DataSource;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        try {
            DataSource dataSource = new DatabaseConfig().createDataSource();
            new DatabaseMigration().migrate(dataSource);
            startConsole(dataSource);
        } catch (DatabaseException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void startConsole(DataSource dataSource) {
        GarmentRepository repository = new JdbcGarmentRepository(dataSource);
        GarmentService service = new GarmentServiceImpl(repository, new GarmentValidator());

        ConsoleHelper helper = new ConsoleHelper(new Scanner(System.in, StandardCharsets.UTF_8));
        ConsoleUI ui = new ConsoleUI(new CommandFactory(service, helper).createCommands(), helper);
        ui.start();
    }
}
