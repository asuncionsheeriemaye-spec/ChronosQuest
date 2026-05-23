package com.app;

public class Main {
    public static void main(String[] args) {
        System.out.println("🔄 Booting Application...");
        
        // This will attempt to read your .env and connect to your database
        DatabaseManager.getConnection();
    }
}
