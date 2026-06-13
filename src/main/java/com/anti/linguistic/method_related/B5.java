package com.anti.linguistic.method_related;

public class B5 {

    private String text;

    public B5(String text) {
        this.text = text;
    }

    // B5: Transformer does NOT return transformed object
    public void toUpperCase() {
        text = text.toUpperCase();
    }

    public String getText() {
        return text;
    }
}
