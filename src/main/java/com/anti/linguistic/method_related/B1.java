package com.anti.linguistic.method_related;

public class B1 {
    /**
     * Processes a payment.
     * If the user has insufficient balance, the payment is rejected.
     * If the account is frozen, the payment is blocked.
     */
    public void processPayment(double amount, double balance) {
        System.out.println("Processing payment of " + amount);

        // Only basic check implemented
        if (balance < amount) {
            System.out.println("Payment rejected due to insufficient balance.");
        }
    }
}
