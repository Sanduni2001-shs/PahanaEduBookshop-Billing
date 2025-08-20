<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="edu.pahana.model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Dashboard - PahanaEduBookshop Billing</title>
</head>
<body style="background-image: url('images/background.jpg'); 
             background-size: cover; 
             background-attachment: fixed; 
             font-family: Arial, sans-serif; 
             color: #fff;">

    <div style="background: rgba(0,0,0,0.6); 
                padding:20px; 
                border-radius:10px; 
                width:50%; 
                margin:auto; 
                margin-top:80px; 
                text-align:center;">

        <!-- Logo -->
        <img src="images/logo.png" alt="Bookshop Logo" width="120" height="120" style="margin-bottom:15px;">

        <!-- Welcome message -->
        <h2>Welcome, <%= user.getUsername() %>!</h2>
        <p>Your role: <%= user.getRole() %></p>
        <hr style="border:1px solid #fff; margin:15px 0;">

        <!-- Navigation links -->
        <a href="customers.jsp" style="color:white; text-decoration:none; display:block; margin:10px; font-size:18px;">📘 Manage Customers</a>
        <a href="items.jsp" style="color:white; text-decoration:none; display:block; margin:10px; font-size:18px;">📚 Manage Items</a>
        <a href="billing.jsp" style="color:white; text-decoration:none; display:block; margin:10px; font-size:18px;">🧾 Create Bill</a>
        <a href="help.jsp" style="color:white; text-decoration:none; display:block; margin:10px; font-size:18px;">❓ Help</a>
        <a href="logout.jsp" style="color:red; text-decoration:none; display:block; margin:10px; font-size:18px;">🚪 Logout</a>
    </div>
</body>
</html>
