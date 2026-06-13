package com.anti.linguistic.method_related;

import java.util.List;

public class B3 {

    private List<String> users = List.of("Alice", "Bob", "Charlie");

    // B3: "Finder" that returns void
    public void findUser(String name) {
        for (String user : users) {
            if (user.equals(name)) {
                System.out.println("Found user: " + user);
                return;
            }
        }
        System.out.println("User not found");
    }
}
