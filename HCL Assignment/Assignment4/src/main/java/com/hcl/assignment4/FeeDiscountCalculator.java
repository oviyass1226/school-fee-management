package com.hcl.assignment4;

/**
 * Assignment 4 — Maven, IDE, and Debugging:
 * Demonstrates a corrected logical defect in discount calculation
 * and captures a self-created stack trace for inspection.
 */
public class FeeDiscountCalculator {

    /**
     * Calculates net payable fee after applying a percentage discount.
     * Logical defect fixed: previously subtracted `discountPercent` directly
     * (`amount - discountPercent`) instead of `amount * (discountPercent / 100.0)`.
     */
    public double calculateNetPayable(double amount, double discountPercent) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative.");
        }
        if (discountPercent < 0 || discountPercent > 100) {
            throw new IllegalArgumentException("Discount percent must be between 0 and 100.");
        }
        double discountAmount = amount * (discountPercent / 100.0);
        return amount - discountAmount;
    }

    /**
     * Parses raw fee input and divides by installment count.
     */
    public int calculateInstallment(String rawAmount, int installments) {
        int amount = Integer.parseInt(rawAmount.trim());
        return amount / installments;
    }

    public static void main(String[] args) {
        FeeDiscountCalculator calc = new FeeDiscountCalculator();
        double net = calc.calculateNetPayable(10000.00, 15.0);
        System.out.printf("Net Payable (10000.00 with 15%% discount): %.2f%n", net);

        System.out.println("\n=== Self-Created Stack Trace Inspection ===");
        try {
            calc.calculateInstallment("12,000", 3);
        } catch (NumberFormatException ex) {
            ex.printStackTrace(System.out);
        }
    }
}
