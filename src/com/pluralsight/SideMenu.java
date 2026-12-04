
package com.pluralsight;

import java.util.Scanner;

public class SideMenu {

    public static Drink chooseDrink(Scanner read) {
        ConsoleUI.showHeader("Choose Your Drink");

        ConsoleUI.showInfo("Pick something refreshing!");

        ConsoleUI.showOption(1, "Coke");
        ConsoleUI.showOption(2, "Sprite");
        ConsoleUI.showOption(3, "Shawn's Lua Lemonade");
        ConsoleUI.showOption(4, "Zurick's Iced Lavender Tea");
        ConsoleUI.showOption(0, "Cancel");

        ConsoleUI.showDivider();
        ConsoleUI.showPrompt("Select your drink: ");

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

        ConsoleUI.showHeader("Choose Drink Size");

        ConsoleUI.showInfo("How thirsty are you today?");

        ConsoleUI.showOption(1, "Small");
        ConsoleUI.showOption(2, "Medium");
        ConsoleUI.showOption(3, "Large");

        ConsoleUI.showDivider();
        ConsoleUI.showPrompt("Select your drink size: ");

        int choice = read.nextInt();

        return switch (choice) {
            case 1 -> "Small";
            case 2 -> "Medium";
            case 3 -> "Large";
            default -> {
                ConsoleUI.showInfo(
                        "Invalid size. Defaulting to Medium."
                );
                yield "Medium";
            }
        };
    }


    public static Chips chooseChips(Scanner read) {

        ConsoleUI.showHeader("Choose Your Chips");

        ConsoleUI.showInfo("Every great sandwich deserves a crunchy side!");

        ConsoleUI.showOption(1, "Plain");
        ConsoleUI.showOption(2, "BBQ");
        ConsoleUI.showOption(3, "Sour Cream & Onion");
        ConsoleUI.showOption(4, "Salt & Vinegar");
        ConsoleUI.showOption(0, "Cancel");

        ConsoleUI.showDivider();
        ConsoleUI.showPrompt("Select your chips: ");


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

        ConsoleUI.showHeader("Choose Your Dessert");

        ConsoleUI.showInfo(
                "Finish your meal with something sweet!"
        );

        ConsoleUI.showOption(1, "Alexis' Chocolate Chip Cookie");
        ConsoleUI.showOption(2, "Hassieb's Baklava");
        ConsoleUI.showOption(3, "Leo's Lemon Cake Slice");
        ConsoleUI.showOption(4, "Fana's Himbasha");
        ConsoleUI.showOption(0, "Cancel");

        ConsoleUI.showDivider();
        ConsoleUI.showPrompt("Select your dessert: ");

        int choice = read.nextInt();

        switch (choice) {
            case 1:
                ConsoleUI.showSuccess(
                        "Added Alexis' Chocolate Chip Cookie!"
                );
                return new Dessert(DessertType.ALEXIS_COOKIE);

            case 2:
                ConsoleUI.showSuccess(
                        "Added Hassieb's Baklava!"
                );
                return new Dessert(DessertType.HASSIEBS_BAKLAVA);

            case 3:
                ConsoleUI.showSuccess(
                        "Added Leo's Lemon Cake Slice!"
                );
                return new Dessert(DessertType.LEOS_LEMON_CAKE);

            case 4:
                ConsoleUI.showSuccess(
                        "Added Fana's Himbasha!"
                );
                return new Dessert(DessertType.FANAS_HIMBASHA);

            case 0:
                ConsoleUI.showInfo("Dessert selection cancelled.");
                return null;

            default:
                ConsoleUI.showError("Invalid dessert choice.");
                return null;
        }
    }

}
