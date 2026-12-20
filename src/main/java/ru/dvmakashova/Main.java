package ru.dvmakashova;

import ru.dvmakashova.config.ShopContext;
import ru.dvmakashova.ex.DatabaseException;
import ru.dvmakashova.service.GarmentService;
import ru.dvmakashova.ui.ConsoleHelper;
import ru.dvmakashova.ui.ConsoleUI;
import ru.dvmakashova.ui.command.CommandFactory;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        try (ShopContext shop = ShopContext.create()) {
            startConsole(shop.getService());
        } catch (DatabaseException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void startConsole(GarmentService service) {
        ConsoleHelper helper = new ConsoleHelper(new Scanner(System.in, StandardCharsets.UTF_8));
        ConsoleUI ui = new ConsoleUI(new CommandFactory(service, helper).createCommands(), helper);
        ui.start();
    }
}
