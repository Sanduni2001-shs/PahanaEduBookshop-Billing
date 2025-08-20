<%@ page contentType="text/html;charset=UTF-8" %>
<%
    // End the session
    session.invalidate();

    // Redirect back to login
    response.sendRedirect("login.jsp");
%>
