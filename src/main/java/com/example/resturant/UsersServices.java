package com.example.resturant;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class UsersServices {

    private static final String SALES_FILE = "sales.txt";

    public static void saveTransaction(String receipt) {
        try (FileWriter fw = new FileWriter(SALES_FILE, true);
             PrintWriter pw = new PrintWriter(fw)) {

            // Add timestamp and separator
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            pw.println("=== " + timestamp + " ===");
            pw.println(receipt);
            pw.println("----------------------------------------\n");

        } catch (IOException e) {
            System.err.println("Failed to save transaction: " + e.getMessage());
        }
    }
}