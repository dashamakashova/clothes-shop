package ru.dvmakashova.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.dvmakashova.entity.Garment;
import ru.dvmakashova.entity.StockLevel;

import java.io.IOException;

@WebServlet("/garments/details")
public class GarmentDetailsServlet extends BaseServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Garment item = garments().getById(readId(request));
        request.setAttribute("item", item);
        request.setAttribute("level", StockLevel.of(item.getQuantity()));
        view(request, response, "garments/details");
    }
}
