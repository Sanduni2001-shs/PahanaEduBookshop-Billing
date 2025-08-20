package edu.pahana.controller;

import edu.pahana.dao.ItemDAO;
import edu.pahana.model.Item;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/items")
public class ItemServlet extends HttpServlet {

    private final ItemDAO itemDAO = new ItemDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Item> items = itemDAO.getAllItems();
        request.setAttribute("items", items);

        request.getRequestDispatcher("items.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("add".equals(action)) {
            String name = request.getParameter("name");
            double price = Double.parseDouble(request.getParameter("price"));
            int quantity = Integer.parseInt(request.getParameter("quantity"));

            Item item = new Item(0, name, price, quantity);
            itemDAO.addItem(item);

        } else if ("delete".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            itemDAO.deleteItem(id);
        }

        response.sendRedirect("items");
    }
}
