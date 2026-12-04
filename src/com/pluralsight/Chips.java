package com.pluralsight;

public class Chips implements PricedItem {

    private ChipType type;

    public Chips(ChipType type) {
        this.type = type;
    }

    public ChipType getType() {
        return type;
    }

    @Override
    public double getPrice() {
        return type.getPrice();
    }
}