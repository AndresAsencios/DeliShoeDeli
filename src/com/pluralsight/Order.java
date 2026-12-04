package com.pluralsight;

import java.util.ArrayList;

public class Order {

    private int itemCount = 0;

    private ArrayList<Sandwich> sandwiches = new ArrayList<>();
    private ArrayList<Drink> drinks = new ArrayList<>();
    private ArrayList<Chips> chips = new ArrayList<>();
    private ArrayList<Dessert> desserts = new ArrayList<>();
    private ArrayList<PricedItem> pricedItems = new ArrayList<>();

    public void addPricedItem(PricedItem item) {
        pricedItems.add(item);
    }
    public double getTotalPrice() {

        double total = 0;

        for (PricedItem item : pricedItems) {
            total += item.getPrice();
        }

        return total;
    }

    public void addItem() {
        itemCount++;
    }

    public int getItemCount() {
        return itemCount;
    }

    public void addSandwich(Sandwich sandwichName) {
        sandwiches.add(sandwichName);
        addPricedItem(sandwichName);
    }
    public int getSandwichCount() {
        return sandwiches.size();
    }
    public Sandwich getSandwich(int index) {
        return sandwiches.get(index);
    }
    public void addDrink(Drink drink) {
        drinks.add(drink);
        addPricedItem(drink);
    }
    public void addChips(Chips selectedChips) {
        chips.add(selectedChips);
        addPricedItem(selectedChips);
    }

    public void addDessert(Dessert selectedDessert) {
        desserts.add(selectedDessert);
        addPricedItem(selectedDessert);
    }
    public void printItemPrices() {
        for (PricedItem item : pricedItems) {
            System.out.printf("Item: $%.2f%n", item.getPrice());
        }
    }
}
