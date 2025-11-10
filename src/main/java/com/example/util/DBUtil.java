package com.example.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/buyme";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "password";// change to your actual password
    //ideally, we use a .env file to store the database credentials but for now we will use hardcoded values

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }
}

