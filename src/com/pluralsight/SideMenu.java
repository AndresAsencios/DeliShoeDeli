
package com.pluralsight;

import java.util.Scanner;

public class SideMenu {

    public static Drink chooseDrink(Scanner read) {
        System.out.println("=== Choose a Drink ===");
        System.out.println("1) Coke");
        System.out.println("2) Sprite");
        System.out.println("3) Shawn's Lua Lemonade");
        System.out.println("4) Zurick's Iced Lavender Tea");
        System.out.println("0) Cancel");
        System.out.print("Enter your choice: ");

        int choice = read.nextInt();
        String flavor;

        switch (choice) {
            case 1:
                flavor = "Coke";
                break;
            case 2:
                flavor = "Sprite";
                break;
            case 3:
                flavor = "Shaun's Lua Lemonade";
                break;
            case 4:
                flavor = "Zurick's Iced lavender Tea";
                break;
            case 0:
                return null;
            default:
                System.out.println("Invalid drink choice.");
                return null;
        }

        String size = chooseDrinkSize(read);
        return new Drink(size, flavor);
    }

    private static String chooseDrinkSize(Scanner read) {
        System.out.println("=== Choose Drink Size ===");
        System.out.println("1) Small");
        System.out.println("2) Medium");
        System.out.println("3) Large");
        System.out.print("Enter your choice: ");

        int choice = read.nextInt();

        return switch (choice) {
            case 1 -> "Small";
            case 2 -> "Medium";
            case 3 -> "Large";
            default -> {
                System.out.println("Invalid size. Defaulting to Medium.");
                yield "Medium";
            }
        };
    }

    public static Chips chooseChips(Scanner read) {
        System.out.println("=== Choose Chips ===");
        System.out.println("1) Plain");
        System.out.println("2) BBQ");
        System.out.println("3) Sour Cream & Onion");
        System.out.println("4) Salt & Vinegar");
        System.out.println("0) Cancel");
        System.out.print("Enter your choice: ");

        int choice = read.nextInt();
        ChipType type;

        switch (choice) {
            case 1:
                type = ChipType.PLAIN;
                break;
            case 2:
                type = ChipType.BBQ;
                break;
            case 3:
                type = ChipType.SOUR_CREAM_ONION;
                break;
            case 4:
                type = ChipType.SALT_VINEGAR;
                break;
            case 0:
                return null;
            default:
                System.out.println("Invalid chips choice.");
                return null;
        }

        return new Chips(type);
    }

    public static Dessert chooseDessert(Scanner read) {
        System.out.println("=== Choose Dessert ===");
        System.out.println("1) Alexis' Chocolate Chip Cookie");
        System.out.println("2) Hassieb's Baklava");
        System.out.println("3) Leo's Lemon Cake Slice");
        System.out.println("4) Fana's Himbasha");
        System.out.println("0) Cancel");
        System.out.print("Enter your choice: ");

        int choice = read.nextInt();

        switch (choice) {
            case 1:
                return new Dessert(DessertType.ALEXIS_COOKIE);
            case 2:
                return new Dessert(DessertType.HASSIEBS_BAKLAVA);
            case 3:
                return new Dessert(DessertType.LEOS_LEMON_CAKE);
            case 4:
                return new Dessert(DessertType.FANAS_HIMBASHA);
            case 0:
                return null;
            default:
                System.out.println("Invalid dessert choice.");
                return null;
        }
    }
}
