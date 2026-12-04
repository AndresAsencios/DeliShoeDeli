package com.pluralsight;

import java.util.Scanner;

public class SandwichMenu {

    public static Sandwich showSandwichMenu(Scanner read) {
        ConsoleUI.showHeader("Sandwich Menu");
        ConsoleUI.showOption(1, "Thuan's Tofu Banh Mi");
        ConsoleUI.showOption(2, "Sama's Halal Chicken Sandwich");
        ConsoleUI.showOption(3, "Andres' BBQ Beef Brisket Sandwich");
        ConsoleUI.showOption(4, "Michael's Tocino Gamble Breakfast Sandwich");
        ConsoleUI.showOption(5, "Ron's Spicy Meat Lover's Sandwich");
        ConsoleUI.showOption(6, "Will's Croissant Egg Sandwich");
        ConsoleUI.showOption(7, "Jofre's Cheese Steak Sandwich");
        ConsoleUI.showOption(8, "Jack's BOMBastic Buttered Grilled Cheese");
        ConsoleUI.showOption(9, "Remsey's Full Stack");
        ConsoleUI.showOption(10, "Build Your Own Sandwich");
        ConsoleUI.showOption(0, "Back to Order Menu");

        ConsoleUI.showDivider();
        ConsoleUI.showPrompt("Choose your sandwich: ");

        int choice = read.nextInt();

        if (choice == 0) {
            return null;
        }

        if (choice < 1 || choice > 10) {
            System.out.println("Invalid sandwich option.");
            return null;
        }

        int size = chooseSandwichSize(read);
        String bread = chooseSandwichBread(read);

        Sandwich sandwich;

        switch (choice) {
            case 1:
                sandwich = new Sandwich(
                        "Thuan's Tofu Bánh Mì", size, bread);

                sandwich.addTopping("Tofu");
                sandwich.addTopping("Cucumbers");
                sandwich.addTopping("Jalapeños");
                sandwich.addTopping("Pickled Carrots");
                sandwich.addTopping("Daikon");
                sandwich.addTopping("Cilantro");
                sandwich.addTopping("Mayo");
                break;

            case 2:
                sandwich = new Sandwich(
                        "Sama's Halal Chicken Sandwich", size, bread);

                sandwich.addTopping("Chicken");
                sandwich.addTopping("Lettuce");
                sandwich.addTopping("Tomatoes");
                sandwich.addTopping("Cucumbers");
                sandwich.addTopping("Onions");
                sandwich.addTopping("Mayo");
                break;

            case 3:
                sandwich = new Sandwich(
                        "Andres' BBQ Beef Brisket Sandwich", size, bread);

                sandwich.addTopping("BBQ Beef Brisket");
                sandwich.addTopping("Cheddar");
                sandwich.addTopping("Onions");
                sandwich.addTopping("Pickles");
                sandwich.addTopping("BBQ Sauce");
                break;

            case 4:
                sandwich = new Sandwich(
                        "Michael's Tocino Gamble Breakfast Sandwich",
                        size, bread);

                sandwich.addTopping("Pork Tocino");
                sandwich.addTopping("Egg");
                sandwich.addTopping("Cheddar");
                sandwich.addTopping("Onions");
                sandwich.addTopping("Mayo");
                break;

            case 5:
                sandwich = new Sandwich(
                        "Ron's Spicy Meat Lover's Sandwich", size, bread);

                sandwich.addTopping("Salami");
                sandwich.addTopping("Ham");
                sandwich.addTopping("Bacon");
                sandwich.addTopping("Provolone");
                sandwich.addTopping("Jalapeños");
                sandwich.addTopping("Peppers");
                sandwich.addTopping("Mustard");
                break;

            case 6:
                sandwich = new Sandwich(
                        "Will's Croissant Egg Sandwich", size, bread);

                sandwich.addTopping("Egg");
                sandwich.addTopping("Bacon");
                sandwich.addTopping("Swiss");
                sandwich.addTopping("Mayo");
                break;

            case 7:
                sandwich = new Sandwich(
                        "Jofre's Cheese Steak Sandwich", size, bread);

                sandwich.addTopping("Steak");
                sandwich.addTopping("Provolone");
                sandwich.addTopping("Onions");
                sandwich.addTopping("Peppers");
                sandwich.addTopping("Mushrooms");
                sandwich.addTopping("Mayo");
                break;

            case 8:
                sandwich = new Sandwich(
                        "Jack's BOMBastic Buttered Grilled Cheese",
                        size, bread);

                sandwich.addTopping("American");
                sandwich.addTopping("Cheddar");
                sandwich.addTopping("Swiss");
                sandwich.addTopping("Butter");
                break;

            case 9:
                sandwich = new Sandwich(
                        "Remsey's Full Stack", size, bread);

                sandwich.addTopping("Roast Beef");
                sandwich.addTopping("Bacon");
                sandwich.addTopping("Gouda");
                sandwich.addTopping("Extra Gouda");
                sandwich.addTopping("Caramelized Onions");
                sandwich.addTopping("Lettuce");
                sandwich.addTopping("Tomatoes");
                sandwich.addTopping("Pickles");
                sandwich.addTopping("Django's Special Sauce");
                break;

            case 10:
                sandwich = new Sandwich(
                        "Build Your Own Sandwich", size, bread);
                break;

            default:
                return null;
        }

        return sandwich;
    }


    public static int chooseSandwichSize(Scanner read) {

        ConsoleUI.showHeader("Choose Sandwich Size");

        ConsoleUI.showOption(1, "4-inch Sandwich");
        ConsoleUI.showOption(2, "8-inch Sandwich");
        ConsoleUI.showOption(3, "12-inch Sandwich");

        ConsoleUI.showDivider();
        ConsoleUI.showPrompt("Select your sandwich size: ");

        int choice = read.nextInt();

        switch (choice) {
            case 1:
                return 4;

            case 2:
                return 8;

            case 3:
                return 12;

            default:
                ConsoleUI.showError(
                        "Invalid size. Defaulting to 8 inches."
                );
                return 8;
        }
    }



    public static String chooseSandwichBread(Scanner read) {

        ConsoleUI.showHeader("Choose Your Bread");

        ConsoleUI.showOption(1, "White Bread");
        ConsoleUI.showOption(2, "Wheat Bread");
        ConsoleUI.showOption(3, "Rye Bread");
        ConsoleUI.showOption(4, "Wrap");

        ConsoleUI.showDivider();
        ConsoleUI.showPrompt("Select your bread: ");

        int choice = read.nextInt();

        switch (choice) {
            case 1:
                return "White";
            case 2:
                return "Wheat";
            case 3:
                return "Rye";
            case 4:
                return "Wrap";
            default:
                ConsoleUI.showError(
                        "Invalid bread choice. Defaulting to White."
                );
                return "White";
        }
    }
}
