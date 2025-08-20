<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login - PahanaEduBookshop Billing</title>
</head>
<body>
    <h2>Login</h2>

    <form action="login" method="post">
        <label>Username:</label>
        <input type="text" name="username" required><br><br>

        <label>Password:</label>
        <input type="password" name="password" required><br><br>

        <button type="submit">Login</button>
    </form>

    <p style="color:red;">
        <%= request.getAttribute("error") != null ? request.getAttribute("error") : "" %>
    </p>
    
    <div style="text-align:center; margin-bottom:20px;">
        <img src="images/logo.png" alt="Bookshop Logo" width="150" height="150">
        <h2>PahanaEduBookshop Billing</h2>
    </div>
</body>
</html>
