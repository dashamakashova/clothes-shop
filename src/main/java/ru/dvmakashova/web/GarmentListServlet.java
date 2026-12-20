package ru.dvmakashova.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.dvmakashova.entity.Category;
import ru.dvmakashova.entity.Garment;
import ru.dvmakashova.entity.StockLevel;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** Каталог: список, поиск по названию и категории, фильтр остатков. */
@WebServlet("/garments")
public class GarmentListServlet extends BaseServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String query = request.getParameter("q");
        query = query == null ? "" : query.trim();
        String search = query.toLowerCase(Locale.ROOT);
        String category = request.getParameter("category");
        Category selected = category == null || category.isBlank() ? null : Category.parse(category);
        boolean lowOnly = "true".equals(request.getParameter("low"));

        List<Garment> source = lowOnly ? garments().findNeedingRestock() : garments().getAll();
        List<Garment> items = source.stream()
                .filter(item -> item.getName().toLowerCase(Locale.ROOT).contains(search))
                .filter(item -> selected == null || item.getCategory() == selected)
                .toList();

        Map<Long, StockLevel> levels = new HashMap<>();
        for (Garment item : items) {
            levels.put(item.getId(), StockLevel.of(item.getQuantity()));
        }

        request.setAttribute("items", items);
        request.setAttribute("levels", levels);
        request.setAttribute("categories", Category.values());
        request.setAttribute("query", query);
        request.setAttribute("selected", selected);
        request.setAttribute("lowOnly", lowOnly);
        view(request, response, "garments/list");
    }
}
