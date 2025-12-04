package com.example;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Java Jenkins Project ===");
        System.out.println("1. Enter custom message");
        System.out.println("2. Execute system command");
        System.out.println("3. Exit");
        System.out.print("Choose option (1-3): ");
        
        String choice = scanner.nextLine();
        
        switch(choice) {
            case "1":
                handleCustomMessage(scanner);
                break;
            case "2":
                handleCommandExecution(scanner);
                break;
            case "3":
                System.out.println("Exiting...");
                break;
            default:
                System.out.println("Invalid choice. Defaulting to Hello World!");
                System.out.println("Hello World!");
        }
        
        scanner.close();
    }
    
    private static void handleCustomMessage(Scanner scanner) {
        System.out.print("Enter your custom message: ");
        String userMessage = scanner.nextLine();
        System.out.println("Your message: " + userMessage);
    }
    
    private static void handleCommandExecution(Scanner scanner) {
        System.out.print("Enter command to execute: ");
        String command = scanner.nextLine();
        
        if (command.trim().isEmpty()) {
            System.out.println("No command provided.");
            return;
        }
        
        System.out.println("Executing command: " + command);
        System.out.println("----------------------------------");
        
        try {
            Process process;
            if (System.getProperty("os.name").toLowerCase().contains("win")) {
                process = Runtime.getRuntime().exec(new String[]{"cmd.exe", "/c", command});
            } else {
                process = Runtime.getRuntime().exec(new String[]{"sh", "-c", command});
            }
            
            BufferedReader reader = new BufferedReader(
                new InputStreamReader(process.getInputStream())
            );
            
            BufferedReader errorReader = new BufferedReader(
                new InputStreamReader(process.getErrorStream())
            );
            
            String line;
            System.out.println("Command Output:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            
            System.out.println("Command Errors (if any):");
            while ((line = errorReader.readLine()) != null) {
                System.out.println(line);
            }
            
            int exitCode = process.waitFor();
            System.out.println("----------------------------------");
            System.out.println("Command exited with code: " + exitCode);
            
        } catch (Exception e) {
            System.out.println("Error executing command: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
