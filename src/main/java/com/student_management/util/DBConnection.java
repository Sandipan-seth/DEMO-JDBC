package com.student_management.util;

import java.sql.*;

public class DBConnection {

    private static final String URL = "jdbc:postgresql://localhost:5432/StudentManagement";
    private static final String USER = "postgres";
    private static final String PASSWORD = "647915";

    public static Connection getConnection() {
        try {
            Connection con = DriverManager.getConnection(
                    URL, USER, PASSWORD
            );
            System.out.println("Database Connected Successfully.....");
            return con;
        } catch (SQLException e) {
            System.out.println("Database Connection Failed!");
            e.printStackTrace();
            return null;
        }
    }
}
