package com.pluralsight;

public enum DessertType {

    ALEXIS_COOKIE("Alexis' Chocolate Chip Cookie", 2.50),
    HASSIEBS_BAKLAVA("Hassieb's Baklava", 3.50),
    LEOS_LEMON_CAKE("Leo's Lemon Cake Slice", 4.00),
    FANAS_HIMBASHA("Fana's Himbasha", 3.00);

    private final String displayName;
    private final double price;

    DessertType(String displayName, double price) {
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