package pl.wsei.store.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pl.wsei.store.service.BasketService;

import java.io.IOException;

@WebServlet(name = "SellFromBasketServlet", value = "/sell-from-basket")
public class SellFromBasketServlet extends HttpServlet {

    private final BasketService basketService = new BasketService();

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String item = request.getParameter("item");
        int quantity;
        try {
            quantity = Integer.parseInt(request.getParameter("quantity"));
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Podaj dodatnią liczbę całkowitą.");
            return;
        }

        if (quantity < 1) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Podaj dodatnią liczbę całkowitą.");
            return;
        }

        boolean sold;
        try {
            sold = basketService.sellItem(item, quantity);
        } catch (Exception e) {
            throw new ServletException("Error removing items from basket", e);
        }
        if (!sold) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "W koszyku nie ma wystarczającej ilości tego produktu.");
            return;
        }

        response.sendRedirect(request.getContextPath() + "/basket-servlet");
    }
}
