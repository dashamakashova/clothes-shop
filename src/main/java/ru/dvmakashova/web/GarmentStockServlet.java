package ru.dvmakashova.web;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.dvmakashova.entity.Garment;
import ru.dvmakashova.ex.ValidationException;
import ru.dvmakashova.util.NumberParser;

import java.io.IOException;

/** Выполняет продажу или пополнение, используя готовую бизнес-логику. */
@WebServlet("/garments/stock")
public class GarmentStockServlet extends BaseServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        long id = readId(request);
        int amount = NumberParser.parseInt(request.getParameter("amount"));
        String action = request.getParameter("action");
        String message;

        if ("sell".equals(action)) {
            int total = garments().sell(id, amount);
            message = "Продано: " + amount + " шт. Сумма: " + total + " руб.";
        } else if ("restock".equals(action)) {
            Garment item = garments().restock(id, amount);
            message = "Остаток пополнен. Сейчас на складе: " + item.getQuantity() + " шт.";
        } else {
            throw new ValidationException("Неизвестная операция");
        }

        redirect(request, response, "/garments/details?id=" + id, message);
    }
}
