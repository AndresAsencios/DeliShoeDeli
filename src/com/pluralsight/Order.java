package com.pluralsight;

import java.util.ArrayList;

public class Order {

    private int itemCount = 0;

    private ArrayList<Sandwich> sandwiches = new ArrayList<>();

    public void addItem() {
        itemCount++;
    }

    public int getItemCount() {
        return itemCount;
    }

    public void addSandwich(String sandwichName) {
        sandwiches.add(sandwichName);
    }
}
