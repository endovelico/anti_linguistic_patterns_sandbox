package com.anti.linguistic.method_related;

public class A1 {

        private double balance;
        private int accessCount;

        public A1(double balance) {
            this.balance = balance;
        }

        // A1: Getter does more than get
        public double getBalance() {
            accessCount++; // side effect
            System.out.println("Balance was accessed " + accessCount + " times.");
            return balance;
        }

}
