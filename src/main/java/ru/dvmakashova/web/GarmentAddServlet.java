package ru.dvmakashova.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.dvmakashova.entity.Category;
import ru.dvmakashova.entity.Garment;
import ru.dvmakashova.ex.ValidationException;
import ru.dvmakashova.util.NumberParser;

import java.io.IOException;

/** GET показывает форму, POST сохраняет новое изделие. */
@WebServlet("/garments/add")
public class GarmentAddServlet extends BaseServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("categories", Category.values());
        view(request, response, "garments/form");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String name = request.getParameter("name");
            String categoryText = request.getParameter("category");
            if (categoryText == null || categoryText.isBlank()) {
                throw new ValidationException("Выберите категорию");
            }
            Category category = Category.parse(categoryText);
            String size = request.getParameter("size");
            int price = NumberParser.parseInt(request.getParameter("price"));
            int quantity = NumberParser.parseInt(request.getParameter("quantity"));
            Garment item = garments().add(name, category, size, price, quantity);
            redirect(request, response, "/garments", "Товар добавлен (ID: " + item.getId() + ")");
        } catch (ValidationException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            request.setAttribute("errorMessage", e.getMessage());
            request.setAttribute("categories", Category.values());
            view(request, response, "garments/form");
        }
    }
}
