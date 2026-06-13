package com.anti.linguistic.method_related;

public class B4 {

    private boolean paid;

    public B4(boolean paid) {
        this.paid = paid;
    }

    // B4: Predicate name but no return value
    public void isPaid() {
        if (paid) {
            System.out.println("Order is paid");
        } else {
            System.out.println("Order is NOT paid");
        }
    }
}
