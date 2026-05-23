package com.app;

import io.github.cdimascio.dotenv.Dotenv;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseManager {
    private static Connection connection = null;

    public static Connection getConnection() {
        if (connection != null) {
            return connection; 
        }

        try {
            // Automatically loads your local .env file
            Dotenv dotenv = Dotenv.load();

            String url = dotenv.get("DB_URL");
            String user = dotenv.get("DB_USER");
            String password = dotenv.get("DB_PASSWORD");

            connection = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Secure Database Connection Successful!");

        } catch (SQLException e) {
            System.err.println("❌ Database connection failed! Check your database service.");
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("❌ Could not read the .env file.");
            e.printStackTrace();
        }

        return connection;
    }
   
}
