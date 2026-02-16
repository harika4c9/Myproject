package com.example.RevHireproject;
import java.sql.Connection;

import com.example.RevHireproject.config.DBConnection;
import com.example.RevHireproject.config.DatabaseInitializer;

public class App {
	

    public static void main(String[] args) {

        System.out.println("Application started...");
        
        
        try 
//        This line creates a database connection using try-with-resources, which ensures the connection is automatically closed after use, preventing resource leaks.
        (Connection connection = DBConnection.getConnection()) {

            System.out.println("✅ Successfully connected to the database!");

            // Project logic here
            // service → dao → db

            DatabaseInitializer.runScriptOnce();
            Main gatekeeper = new Main();
            gatekeeper.start();

            
        } catch (Exception e) {
            System.out.println("❌ Database connection failed!");
            e.printStackTrace();
        }
    }
}
