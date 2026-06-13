package com.anti.linguistic.method_related;

public class B2 {

    public void validatePassword(String password) {
        if (password == null || password.length() < 8) {
            System.out.println("Invalid password");
        } else {
            System.out.println("Valid password");
        }
    }
}
