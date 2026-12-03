Day 14 – Concession Integration

Objective

Integrate the concession strategy directly into the invoice so that discounted amounts are considered during payment processing.

Tasks Completed

1. Updated Invoice Class

Added a finalAmount variable to store the discounted invoice amount.

Initialized finalAmount in the Invoice constructor.

Added the applyConcession() method.

Added validation to prevent null concession strategies.

Prevented concessions from being applied after a payment has been made.

2. Updated Invoice Calculations

Updated getBalance() to calculate the balance using the discounted amount when available.

Added getFinalAmount() to retrieve the actual invoice amount.

Updated recordPayment() to check the payment status against the final invoice amount.

Updated displayInvoice() to display the original and final invoice amounts.

3. Main Application Integration

Updated Main.java to apply a percentage-based concession directly to the invoice.

Integrated the discounted amount with the existing payment service.

Verified that payment processing uses the discounted invoice amount.

Example

Description

Amount

Tuition Fee

Rs. 20,000

Transport Fee

Rs. 5,000

Original Total

Rs. 25,000

10% Concession

Rs. 2,500

Final Invoice Amount

Rs. 22,500

Amount Paid

Rs. 5,000

Outstanding Balance

Rs. 17,500

Concepts Learned

Applying interfaces through the Strategy Design Pattern.

Updating object state.

Using BigDecimal for financial calculations.

Integrating concession calculations with payment processing.

Validating business rules.

Outcome

Successfully integrated concession calculations with invoice and payment processing. The discounted invoice amount is now used to calculate outstanding balances and payment status.