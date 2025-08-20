<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Create Bill</title>
</head>
<body>
    <h2>Billing Page</h2>

    <form action="billing" method="post">
        <label>Customer ID:</label>
        <input type="number" name="customerId" required><br><br>

        <h3>Bill Items</h3>
        <table border="1" cellpadding="5" id="itemsTable">
            <tr>
                <th>Item ID</th><th>Quantity</th><th>Price</th>
            </tr>
            <tr>
                <td><input type="number" name="itemId" required></td>
                <td><input type="number" name="quantity" required></td>
                <td><input type="number" step="0.01" name="price" required></td>
            </tr>
        </table>
        <br>
        <button type="button" onclick="addRow()">Add More Item</button><br><br>

        <button type="submit">Generate Bill</button>
    </form>

    <script>
        function addRow() {
            let table = document.getElementById("itemsTable");
            let row = table.insertRow(-1);

            let c1 = row.insertCell(0);
            let c2 = row.insertCell(1);
            let c3 = row.insertCell(2);

            c1.innerHTML = '<input type="number" name="itemId" required>';
            c2.innerHTML = '<input type="number" name="quantity" required>';
            c3.innerHTML = '<input type="number" step="0.01
