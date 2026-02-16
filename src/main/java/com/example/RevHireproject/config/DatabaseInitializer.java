package com.example.RevHireproject.config;


import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.*;
import java.util.stream.Collectors;

public class DatabaseInitializer {

   public static void runScriptOnce() {
    try (Connection conn = DBConnection.getConnection()) {
        // 1. Get ALL tables in your schema in ONE hit
        Set<String> actualTables = new HashSet<>();
//        DatabaseMetaData is used to inspect database structure dynamically.
        ResultSet rs = conn.getMetaData().getTables(null, "USR_REV", "%", new String[]{"TABLE"});
        while (rs.next()) {
            actualTables.add(rs.getString("TABLE_NAME").toUpperCase());
        }

        // required tables for user
        String[] expected = {"USERS", "JOBS", "PROJECTS", "CERTIFICATIONS", "JOB_APPLICATIONS"};
        
        boolean missingSomething = false;
        for (String table : expected) {
            if (!actualTables.contains(table)) {
                missingSomething = true;
                break;
            }
        }

        if (missingSomething) {
            executeSQL(conn);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
}
   
//   This method checks whether required tables already exist in the database using metadata.
//   If any table is missing, it executes the schema creation script.
//   This ensures the database is initialized only once and avoids redundant DDL execution.

    private static void executeSQL(Connection conn) {
        // 2. Read schema.sql from src/main/resources
        try (InputStream is = DatabaseInitializer.class.getClassLoader().getResourceAsStream("schema.sql");
             BufferedReader reader = new BufferedReader(new InputStreamReader(is));
             Statement stmt = conn.createStatement()) {

            String sql = reader.lines().collect(Collectors.joining("\n"));
            
            // 3. Split by semicolon and execute one query at a time
            String[] queries = sql.split(";");
            for (String query : queries) {
                if (!query.trim().isEmpty()) {
                    stmt.execute(query);
                }
            }
            System.out.println("All 14 RevHire tables created successfully!");

        } catch (Exception e) {
            System.err.println("Error executing schema script: " + e.getMessage());
        }
    }
    
//    This method loads an SQL schema file from resources, reads it into memory, splits it into individual SQL statements, and executes them using JDBC. It uses try-with-resources to ensure proper cleanup and runs only when database tables are missing.
}