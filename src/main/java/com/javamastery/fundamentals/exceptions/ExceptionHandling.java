package com.javamastery.fundamentals.exceptions;

import java.io.*;

/**
 * EXCEPTION HANDLING DI JAVA
 * Menangani error dan kondisi exceptional dalam program.
 */
public class ExceptionHandling {

    public static void main(String[] args) {
        System.out.println("=== EXCEPTION HANDLING ===\n");

        tryCatchDemo();
        multiCatchDemo();
        finallyDemo();
        throwDemo();
        customExceptionDemo();
        tryWithResourcesDemo();
    }

    // TRY-CATCH BASIC
    public static void tryCatchDemo() {
        System.out.println("🛡️ TRY-CATCH BASIC");
        System.out.println("-".repeat(40));

        try {
            int result = 10 / 0; // ArithmeticException
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Tidak bisa membagi dengan nol!");
            System.out.println("Message: " + e.getMessage());
        }

        // Array index exception
        try {
            int[] arr = { 1, 2, 3 };
            System.out.println(arr[10]); // ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Index array di luar batas!");
        }
    }

    // MULTI-CATCH
    public static void multiCatchDemo() {
        System.out.println("\n📚 MULTI-CATCH");
        System.out.println("-".repeat(40));

        String[] data = { "10", "abc", null };

        for (String s : data) {
            try {
                int num = Integer.parseInt(s);
                System.out.println("Parsed: " + num);
            } catch (NumberFormatException e) {
                System.out.println("Error: '" + s + "' bukan angka valid");
            } catch (NullPointerException e) {
                System.out.println("Error: nilai null");
            }
        }

        // Multi-catch dengan | (Java 7+)
        try {
            String text = null;
            text.length(); // NullPointerException
        } catch (NullPointerException | IllegalArgumentException e) {
            System.out.println("Caught: " + e.getClass().getSimpleName());
        }
    }

    // FINALLY BLOCK
    public static void finallyDemo() {
        System.out.println("\n🔒 FINALLY BLOCK");
        System.out.println("-".repeat(40));

        try {
            System.out.println("1. Try block - opening resource");
            int result = 10 / 2;
            System.out.println("2. Result: " + result);
        } catch (Exception e) {
            System.out.println("Catch block");
        } finally {
            // Finally SELALU dieksekusi
            System.out.println("3. Finally block - cleanup (selalu dieksekusi)");
        }

        // Finally dengan exception
        try {
            System.out.println("\nDengan exception:");
            throw new RuntimeException("Test");
        } catch (RuntimeException e) {
            System.out.println("Caught exception");
        } finally {
            System.out.println("Finally tetap jalan!");
        }
    }

    // THROW AND THROWS
    public static void throwDemo() {
        System.out.println("\n🎯 THROW & THROWS");
        System.out.println("-".repeat(40));

        try {
            validateAge(15);
        } catch (IllegalArgumentException e) {
            System.out.println("Validation failed: " + e.getMessage());
        }

        try {
            validateAge(25);
            System.out.println("Age 25 is valid!");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Method dengan throws declaration
    public static void validateAge(int age) throws IllegalArgumentException {
        if (age < 18) {
            throw new IllegalArgumentException("Umur harus >= 18, got: " + age);
        }
    }

    // CUSTOM EXCEPTION
    public static void customExceptionDemo() {
        System.out.println("\n🎨 CUSTOM EXCEPTION");
        System.out.println("-".repeat(40));

        try {
            withdraw(500000, 1000000);
            System.out.println("Withdraw berhasil!");
        } catch (InsufficientBalanceException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("Saldo saat ini: Rp " + e.getCurrentBalance());
        }
    }

    public static void withdraw(double balance, double amount)
            throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException(
                    "Saldo tidak cukup untuk penarikan Rp " + amount,
                    balance);
        }
    }

    // TRY-WITH-RESOURCES (Java 7+)
    public static void tryWithResourcesDemo() {
        System.out.println("\n📂 TRY-WITH-RESOURCES");
        System.out.println("-".repeat(40));

        // Resource otomatis ditutup setelah try block
        String content = "Hello, Java Mastery!";

        try (ByteArrayInputStream bais = new ByteArrayInputStream(content.getBytes());
                BufferedReader reader = new BufferedReader(new InputStreamReader(bais))) {

            String line = reader.readLine();
            System.out.println("Read: " + line);

        } catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
        }
        // Resource otomatis close di sini!

        System.out.println("Resources automatically closed!");
    }
}

// Custom Exception class
class InsufficientBalanceException extends Exception {
    private double currentBalance;

    public InsufficientBalanceException(String message, double balance) {
        super(message);
        this.currentBalance = balance;
    }

    public double getCurrentBalance() {
        return currentBalance;
    }
}
