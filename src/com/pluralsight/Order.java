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

    public void addSandwich(Sandwich sandwichName) {
        sandwiches.add(sandwichName);
    }
    public int getSandwichCount() {
        return sandwiches.size();
    }
    public Sandwich getSandwich(int index) {
        return sandwiches.get(index);
    }
}
