package com.example.RevHireproject.config;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
    private static final String USER = "usr_rev"; 
    private static final String PASSWORD = "usr_rev"; 

    public static Connection getConnection() throws SQLException {
        try {
//        	This step ensures the JDBC driver is loaded before creating a connection
            Class.forName("oracle.jdbc.driver.OracleDriver");
//            This line establishes a connection to the Oracle database.
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Oracle JDBC Driver not found. Add ojdbc11.jar to build path.");
        }
    }
}

//First, the Oracle JDBC driver is loaded using Class.forName.
//Then DriverManager establishes a connection using URL, username, and password.
//If the driver is missing, a SQLException is thrown with a clear message.
