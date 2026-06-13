package com.anti.linguistic.method_related;

public class A3 {
    private String name;

    // A3: Setter returns a value (unexpected behavior)
    public String setName(String name) {
        this.name = name;
        return "Name updated to: " + name;
    }
}
