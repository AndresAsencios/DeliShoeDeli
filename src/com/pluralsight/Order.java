package com.pluralsight;

import java.util.ArrayList;

public class Order {

    private int itemCount = 0;

    private ArrayList<Sandwich> sandwiches = new ArrayList<>();
    private ArrayList<Drink> drinks = new ArrayList<>();
    private ArrayList<Chips> chips = new ArrayList<>();
    private ArrayList<Dessert> desserts = new ArrayList<>();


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
    public void addDrink(Drink drink) {
        drinks.add(drink);
    }
    public void addChips(Chips selectedChips) {
        chips.add(selectedChips);
    }

    public void addDessert(Dessert selectedDessert) {
        desserts.add(selectedDessert);
    }
}
