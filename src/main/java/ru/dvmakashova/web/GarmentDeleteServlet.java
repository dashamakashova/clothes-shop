package ru.dvmakashova.web;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/garments/delete")
public class GarmentDeleteServlet extends BaseServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        garments().delete(readId(request));
        redirect(request, response, "/garments", "Товар удалён");
    }
}
