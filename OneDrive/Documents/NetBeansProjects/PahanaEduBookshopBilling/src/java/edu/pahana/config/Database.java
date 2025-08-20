package edu.pahana.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
   private static final String URL = "jdbc:mysql://localhost:3308/pahana_billing?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";   // default for XAMPP
private static final String PASSWORD = "";   // leave empty unless you set one

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
