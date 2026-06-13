package com.anti.linguistic.attribute_related;

import java.util.List;

public class D1 {

    // D1: singular name, but plural type
    private List<String> player = List.of("Alice", "Bob", "Charlie");

    public List<String> getPlayer() {
        return player;
    }
}
