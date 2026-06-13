package com.anti.linguistic.antonym_related;

public class C2 {

    /**
     * Applies a discount to the price and returns the final price.
     * This method does NOT modify the original value.
     */
    // C2 - Documentation contradicts the method signature.
    public void applyDiscount(double price) {
        price = price * 0.9;
        System.out.println("Discounted price: " + price);
    }
}
