<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="edu.pahana.model.Item" %>
<%
    List<Item> items = (List<Item>) request.getAttribute("items");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Items</title>
</head>
<body>
    <h2>Item Management</h2>

    <!-- Add New Item Form -->
    <form action="items" method="post">
        <input type="hidden" name="action" value="add">
        <label>Name:</label>
        <input type="text" name="name" required>
        <label>Price:</label>
        <input type="number" step="0.01" name="price" required>
        <label>Quantity:</label>
        <input type="number" name="quantity" required>
        <button type="submit">Add Item</button>
    </form>

    <h3>Item List</h3>
    <table border="1" cellpadding="5">
        <tr>
            <th>ID</th><th>Name</th><th>Price</th><th>Quantity</th><th>Action</th>
        </tr>
        <%
            if (items != null) {
                for (Item i : items) {
        %>
        <tr>
            <td><%= i.getId() %></td>
            <td><%= i.getName() %></td>
            <td><%= i.getPrice() %></td>
            <td><%= i.getQuantity() %></td>
            <td>
                <form action="items" method="post" style="display:inline;">
                    <input type="hidden" name="action" value="delete">
                    <input type="hidden" name="id" value="<%= i.getId() %>">
                    <button type="submit">Delete</button>
                </form>
            </td>
        </tr>
        <%
                }
            }
        %>
    </table>

    <br>
    <a href="dashboard.jsp">⬅ Back to Dashboard</a>
</body>
</html>