package ru.dvmakashova.web;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import ru.dvmakashova.config.ShopContext;

/** Подготавливает БД и сервис один раз при запуске веб-приложения. */
@WebListener
public class AppContextListener implements ServletContextListener {

    public static final String SERVICE_ATTRIBUTE = "garmentService";

    private ShopContext shop;

    @Override
    public void contextInitialized(ServletContextEvent event) {
        shop = ShopContext.create();
        event.getServletContext().setAttribute(SERVICE_ATTRIBUTE, shop.getService());
    }

    @Override
    public void contextDestroyed(ServletContextEvent event) {
        if (shop != null) {
            shop.close();
        }
    }
}
