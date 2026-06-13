package com.anti.linguistic.method_related;

public class B7 {

    private String name = "Alice";
    private double salary = 5000;

    // B7: getter returns the wrong attribute
    public String getName() {
        return String.valueOf(salary);
    }
}
