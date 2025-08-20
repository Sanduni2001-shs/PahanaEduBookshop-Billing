package edu.pahana.controller;

import edu.pahana.config.Database;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/testdb")
public class TestDBServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {
            try (Connection conn = Database.getConnection()) {
                out.println("<h2>✅ Connected to DB successfully!</h2>");
            } catch (SQLException e) {
                out.println("<h2>❌ Database connection failed: " + e.getMessage() + "</h2>");
                e.printStackTrace();
            }
        }
    }
}
