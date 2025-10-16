package com.rizvi.service;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ShoppingCart {
    // This should be prototype because each user needs their own cart
    private List<String> items = new ArrayList<>();

    public void addItem(String item) {
        items.add(item);
        System.out.println("Added item: " + item + " to cart: " + this);
    }

    public List<String> getItems() {
        return new ArrayList<>(items);
    }
}
