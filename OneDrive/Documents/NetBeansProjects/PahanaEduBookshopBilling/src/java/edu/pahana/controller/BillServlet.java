package edu.pahana.controller;

import edu.pahana.dao.BillDAO;
import edu.pahana.model.Bill;
import edu.pahana.model.BillItem;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/billing")
public class BillServlet extends HttpServlet {

    private final BillDAO billDAO = new BillDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int customerId = Integer.parseInt(request.getParameter("customerId"));
            String[] itemIds = request.getParameterValues("itemId");
            String[] quantities = request.getParameterValues("quantity");
            String[] prices = request.getParameterValues("price");

            List<BillItem> billItems = new ArrayList<>();
            double total = 0;

            for (int i = 0; i < itemIds.length; i++) {
                int itemId = Integer.parseInt(itemIds[i]);
                int qty = Integer.parseInt(quantities[i]);
                double price = Double.parseDouble(prices[i]);

                total += price * qty;

                billItems.add(new BillItem(0, 0, itemId, qty, price));
            }

            String date = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
            Bill bill = new Bill(0, customerId, date, total);
            bill.setItems(billItems);

            int billId = billDAO.createBill(bill);

            response.sendRedirect("invoice.jsp?billId=" + billId);

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("billing.jsp?error=1");
        }
    }
}
