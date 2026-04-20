package com.profilemanagement.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // === CHANGE THESE IF YOUR MySQL DETAILS ARE DIFFERENT ===
    private static final String URL = "jdbc:mysql://localhost:3306/user";
    private static final String USER = "root";
    private static final String PASSWORD = "9580";

    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Load MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            // No print here (we don't want spam in console)
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL Driver not found! Did you add the connector jar?");
        } catch (SQLException e) {
            System.err.println("Database connection failed!");
            System.err.println("Check: 1) MySQL server running? 2) Password correct? 3) Database 'user' exists?");
            e.printStackTrace();
        }
        return conn;
    }
}