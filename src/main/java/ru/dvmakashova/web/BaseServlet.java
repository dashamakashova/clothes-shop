package ru.dvmakashova.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import ru.dvmakashova.ex.EntityNotFoundException;
import ru.dvmakashova.ex.NotEnoughStockException;
import ru.dvmakashova.ex.ValidationException;
import ru.dvmakashova.service.GarmentService;
import ru.dvmakashova.util.NumberParser;

import java.io.IOException;

/** Общие операции для сервлетов: доступ к сервису, кодировка и ошибки. */
public abstract class BaseServlet extends HttpServlet {

    protected GarmentService garments() {
        return (GarmentService) getServletContext()
                .getAttribute(AppContextListener.SERVICE_ATTRIBUTE);
    }

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        if ("GET".equals(request.getMethod())) {
            HttpSession session = request.getSession(false);
            if (session != null) {
                request.setAttribute("notice", session.getAttribute("notice"));
                session.removeAttribute("notice");
            }
        }

        try {
            super.service(request, response);
        } catch (EntityNotFoundException e) {
            showError(request, response, HttpServletResponse.SC_NOT_FOUND, e.getMessage());
        } catch (ValidationException | NotEnoughStockException e) {
            showError(request, response, HttpServletResponse.SC_BAD_REQUEST, e.getMessage());
        }
    }

    protected void view(HttpServletRequest request, HttpServletResponse response, String name)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/" + name + ".jsp")
                .forward(request, response);
    }

    protected long readId(HttpServletRequest request) {
        long id = NumberParser.parseLong(request.getParameter("id"));
        if (id <= 0) {
            throw new ValidationException("Идентификатор должен быть положительным");
        }
        return id;
    }

    protected void redirect(HttpServletRequest request, HttpServletResponse response,
                            String path, String message) throws IOException {
        request.getSession().setAttribute("notice", message);
        response.sendRedirect(request.getContextPath() + path);
    }

    private void showError(HttpServletRequest request, HttpServletResponse response,
                           int status, String message) throws ServletException, IOException {
        response.setStatus(status);
        request.setAttribute("errorStatus", status);
        request.setAttribute("errorMessage", message);
        view(request, response, "error");
    }
}
