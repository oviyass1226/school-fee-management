package com.atm;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.Scanner;

/**
 * Day 3 - Control Flow:
 * ATM Simulator demonstrating:
 *  - 3 PIN attempts with break on successful authentication
 *  - do-while menu loop + switch statement
 *  - Input validation with continue on invalid entries
 *  - Enhanced-for loop for printing the mini-statement
 *  - Maven profile properties loaded from app.properties
 */
public class AtmSimulator {

    private static final String VALID_PIN = "1234";
    private static final int MAX_PIN_ATTEMPTS = 3;

    public static void main(String[] args) {
        Properties config = loadConfig();
        String environment = config.getProperty("app.environment", "dev");
        String banner = config.getProperty("atm.banner", "DEV ATM Sandbox");
        double dailyLimit = Double.parseDouble(config.getProperty("atm.daily.limit", "20000"));

        double balance = 15_000.00;
        double withdrawnToday = 0.00;
        List<String> miniStatement = new ArrayList<>();
        miniStatement.add(String.format("Opening Balance: %.2f", balance));

        System.out.printf("=== %s [env=%s, dailyLimit=%.2f] ===%n", banner, environment, dailyLimit);

        try (Scanner scanner = new Scanner(System.in)) {
            if (!authenticatePin(scanner)) {
                System.out.println("Card blocked after 3 failed PIN attempts.");
                return;
            }

            boolean running = true;
            do {
                printMenu();
                String rawChoice = readLineOrNull(scanner);
                if (rawChoice == null) {
                    break;
                }

                int choice;
                try {
                    choice = Integer.parseInt(rawChoice.trim());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input: please enter a numeric menu option (1-5).");
                    continue;
                }

                if (choice < 1 || choice > 5) {
                    System.out.println("Invalid option (" + choice + "). Choose between 1 and 5.");
                    continue;
                }

                switch (choice) {
                    case 1 -> System.out.printf("Current Balance: %.2f%n", balance);
                    case 2 -> {
                        Double amount = readValidAmount(scanner, "Enter deposit amount: ");
                        if (amount == null) {
                            continue;
                        }
                        balance += amount;
                        String record = String.format("DEPOSIT  +%.2f | Balance: %.2f", amount, balance);
                        miniStatement.add(record);
                        System.out.println("Deposit successful. " + record);
                    }
                    case 3 -> {
                        Double amount = readValidAmount(scanner, "Enter withdrawal amount: ");
                        if (amount == null) {
                            continue;
                        }
                        if (amount > balance) {
                            System.out.printf("Insufficient funds. Available balance: %.2f%n", balance);
                            continue;
                        }
                        if (withdrawnToday + amount > dailyLimit) {
                            System.out.printf("Exceeds daily limit (%.2f). Remaining limit: %.2f%n",
                                    dailyLimit, dailyLimit - withdrawnToday);
                            continue;
                        }
                        balance -= amount;
                        withdrawnToday += amount;
                        String record = String.format("WITHDRAW -%.2f | Balance: %.2f", amount, balance);
                        miniStatement.add(record);
                        System.out.println("Withdrawal successful. " + record);
                    }
                    case 4 -> printMiniStatement(miniStatement);
                    case 5 -> {
                        System.out.println("Thank you for using " + banner + ". Goodbye!");
                        running = false;
                    }
                }
            } while (running);
        }
    }

    private static boolean authenticatePin(Scanner scanner) {
        boolean authenticated = false;
        for (int attempt = 1; attempt <= MAX_PIN_ATTEMPTS; attempt++) {
            System.out.printf("Enter PIN (Attempt %d/%d): ", attempt, MAX_PIN_ATTEMPTS);
            String enteredPin = readLineOrNull(scanner);
            if (enteredPin == null) {
                break;
            }
            System.out.println(enteredPin.trim());
            if (VALID_PIN.equals(enteredPin.trim())) {
                System.out.println("PIN verified successfully.");
                authenticated = true;
                break;
            }
            System.out.println("Incorrect PIN. Attempts remaining: " + (MAX_PIN_ATTEMPTS - attempt));
        }
        return authenticated;
    }

    private static void printMenu() {
        System.out.println("\n--- ATM Menu ---");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Mini-Statement");
        System.out.println("5. Exit");
        System.out.print("Choose option: ");
    }

    private static Double readValidAmount(Scanner scanner, String prompt) {
        System.out.print(prompt);
        String raw = readLineOrNull(scanner);
        if (raw == null) {
            return null;
        }
        System.out.println(raw.trim());
        try {
            double amount = Double.parseDouble(raw.trim());
            if (amount <= 0) {
                System.out.println("Invalid amount: must be greater than zero.");
                return null;
            }
            return amount;
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount: please enter a valid number.");
            return null;
        }
    }

    private static void printMiniStatement(List<String> miniStatement) {
        System.out.println("\n=== Mini-Statement ===");
        for (String entry : miniStatement) {
            System.out.println(" - " + entry);
        }
    }

    private static String readLineOrNull(Scanner scanner) {
        return scanner.hasNextLine() ? scanner.nextLine() : null;
    }

    private static Properties loadConfig() {
        Properties props = new Properties();
        try (InputStream in = AtmSimulator.class.getResourceAsStream("/app.properties")) {
            if (in != null) {
                props.load(in);
            }
        } catch (IOException e) {
            System.err.println("Warning: could not load app.properties (" + e.getMessage() + ")");
        }
        return props;
    }
}
