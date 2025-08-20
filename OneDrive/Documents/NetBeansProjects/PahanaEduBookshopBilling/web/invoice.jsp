<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="edu.pahana.dao.BillDAO,edu.pahana.model.Bill,edu.pahana.model.BillItem,java.util.*" %>
<%
    int billId = Integer.parseInt(request.getParameter("billId"));
    BillDAO billDAO = new BillDAO();
    Bill bill = billDAO.getBill(billId);
%>
<!DOCTYPE html>
<html>
<head>
    <title>Invoice</title>
</head>
<body>
    <h2>Invoice</h2>

    <% if (bill != null) { %>
        <p><b>Bill ID:</b> <%= bill.getId() %></p>
        <p><b>Customer ID:</b> <%= bill.getCustomerId() %></p>
        <p><b>Date:</b> <%= bill.getDate() %></p>
        <p><b>Total:</b> Rs. <%= bill.getTotal() %></p>

        <h3>Items</h3>
        <table border="1" cellpadding="5">
            <tr>
                <th>Item ID</th><th>Quantity</th><th>Price</th>
            </tr>
            <% for (BillItem i : bill.getItems()) { %>
                <tr>
                    <td><%= i.getItemId() %></td>
                    <td><%= i.getQuantity() %></td>
                    <td><%= i.getPrice() %></td>
                </tr>
            <% } %>
        </table>
    <% } else { %>
        <p>No bill found.</p>
    <% } %>

    <br>
    <a href="dashboard.jsp">⬅ Back to Dashboard</a>
</body>
</html>
