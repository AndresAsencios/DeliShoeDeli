package com.pluralsight;

public enum ChipType {

    PLAIN("Plain", 1.50),
    BBQ("BBQ", 1.50),
    SOUR_CREAM_ONION("Sour Cream & Onion", 1.75),
    SALT_VINEGAR("Salt & Vinegar", 1.50);

    private final String displayName;
    private final double price;

    ChipType(String displayName, double price) {
        this.displayName = displayName;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return displayName;
    }
}