package com.pluralsight;

import java.util.ArrayList;

public class Sandwich implements PricedItem {

    private String name;
    private int size;
    private String bread;
    private boolean toasted = false;
    private ArrayList<String> toppings = new ArrayList<>();

    private int extraMeatCount = 0;
    private int extraCheeseCount = 0;

    public Sandwich(String name, int size, String bread) {
        this.name = name;
        this.size = size;
        this.bread = bread;
    }

    public String getName() {
        return name;
    }

    public int getSize() {
        return size;
    }

    public String getBread() {
        return bread;
    }
    public void setToasted(boolean toasted) {
        this.toasted = toasted;
    }

    public boolean isToasted() {
        return toasted;
    }

    public ArrayList<String> getToppings() {
        return toppings;
    }

    public void addTopping(String topping) {
        toppings.add(topping);
    }

    public boolean addExtraMeat() {
        if (extraMeatCount < 2) {
            extraMeatCount++;
            return true;
        }

        System.out.println("Only 2 extra meat portions allowed.");
        return false;
    }

    public boolean addExtraCheese() {
        if (extraCheeseCount < 2) {
            extraCheeseCount++;
            return true;
        }

        System.out.println("Only 2 extra cheese portions allowed.");
        return false;
    }

    public double getExtraMeatPrice() {
        switch (size) {
            case 4:
                return extraMeatCount * 1.00;
            case 8:
                return extraMeatCount * 2.00;
            case 12:
                return extraMeatCount * 3.00;
            default:
                return 0.00;
        }
    }

    public double getExtraCheesePrice() {
        switch (size) {
            case 4:
                return extraCheeseCount * 0.50;
            case 8:
                return extraCheeseCount * 1.00;
            case 12:
                return extraCheeseCount * 1.50;
            default:
                return 0.00;
        }
    }

    public void removeTopping(String topping) {
        boolean removed = toppings.remove(topping);

        if (!removed) {
            return;
        }

        if (topping.startsWith("Extra ")) {
            String ingredient = topping.substring(6);

            switch (ingredient) {
                case "Steak":
                case "Ham":
                case "Salami":
                case "Roast Beef":
                case "Chicken":
                case "Bacon":
                    if (extraMeatCount > 0) {
                        extraMeatCount--;
                    }
                    break;

                case "American":
                case "Provolone":
                case "Cheddar":
                case "Swiss":
                    if (extraCheeseCount > 0) {
                        extraCheeseCount--;
                    }
                    break;
            }
        }
    }

    public void setToppings(ArrayList<String> toppings) {
        this.toppings = toppings;
    }

    @Override
    public double getPrice() {
        double basePrice;

        boolean isBuildYourOwn =
                name.equals("Build Your Own Sandwich");

        if (isBuildYourOwn) {
            switch (size) {
                case 4:
                    basePrice = 5.50;
                    break;
                case 8:
                    basePrice = 7.00;
                    break;
                case 12:
                    basePrice = 8.50;
                    break;
                default:
                    basePrice = 0.00;
            }
        } else {
            switch (size) {
                case 4:
                    basePrice = 7.50;
                    break;
                case 8:
                    basePrice = 10.00;
                    break;
                case 12:
                    basePrice = 12.50;
                    break;
                default:
                    basePrice = 0.00;
            }
        }

        return basePrice
                + getExtraMeatPrice()
                + getExtraCheesePrice();
    }
}