package com.pluralsight;

public class Dessert implements PricedItem {

    private DessertType type;

    public Dessert(DessertType type) {
        this.type = type;
    }

    public String getName() {
        return type.toString();
    }

    @Override
    public double getPrice() {
        return type.getPrice();
    }
}