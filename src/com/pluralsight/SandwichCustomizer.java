package com.pluralsight;

import java.util.Scanner;

public class SandwichCustomizer {

    public static void chooseSandwichMeat(Scanner read, Sandwich sandwich) {
        ConsoleUI.showHeader("Choose Your Meat");

        ConsoleUI.showOption(1, "Steak");
        ConsoleUI.showOption(2, "Ham");
        ConsoleUI.showOption(3, "Salami");
        ConsoleUI.showOption(4, "Roast Beef");
        ConsoleUI.showOption(5, "Chicken");
        ConsoleUI.showOption(6, "Bacon");

        ConsoleUI.showDivider();
        ConsoleUI.showPrompt("Select your meat: ");

        String meat = switch (read.nextInt()) {
            case 1 -> "Steak";
            case 2 -> "Ham";
            case 3 -> "Salami";
            case 4 -> "Roast Beef";
            case 5 -> "Chicken";
            case 6 -> "Bacon";
            default -> "";
        };

        if (meat.isEmpty()) {
            return;
        }

        sandwich.addTopping(meat);

        for (int i = 0; i < 2; i++) {
            System.out.print("Would you like extra meat? (yes/no): ");

            if (!read.next().equalsIgnoreCase("yes")) {
                break;
            }

            if (sandwich.addExtraMeat()) {
                sandwich.addTopping("Extra " + meat);
                System.out.println("Added Extra " + meat);
            }
        }
    }


    public static void chooseSandwichCheese(
            Scanner read, Sandwich sandwich) {

        ConsoleUI.showHeader("Choose Your Cheese");

        ConsoleUI.showOption(1, "American");
        ConsoleUI.showOption(2, "Provolone");
        ConsoleUI.showOption(3, "Cheddar");
        ConsoleUI.showOption(4, "Swiss");
        ConsoleUI.showOption(0, "No Cheese");

        ConsoleUI.showDivider();
        ConsoleUI.showPrompt("Select your cheese: ");

        String cheese = switch (read.nextInt()) {
            case 1 -> "American";
            case 2 -> "Provolone";
            case 3 -> "Cheddar";
            case 4 -> "Swiss";
            default -> "";
        };

        if (cheese.isEmpty()) {
            return;
        }

        sandwich.addTopping(cheese);
        ConsoleUI.showSuccess("Added " + cheese);

        for (int i = 0; i < 2; i++) {

            ConsoleUI.showPrompt(
                    "Would you like extra cheese? (yes/no): "
            );

            if (!read.next().equalsIgnoreCase("yes")) {
                break;
            }

            if (sandwich.addExtraCheese()) {
                sandwich.addTopping("Extra " + cheese);
                ConsoleUI.showSuccess("Added Extra " + cheese);
            }
        }
    }



    public static void chooseSignatureExtraMeat(
            Scanner read, Sandwich sandwich) {

        for (int i = 0; i < 2; i++) {

            ConsoleUI.showHeader("Add Extra Meat");

            ConsoleUI.showInfo(
                    "You can add up to 2 extra meat portions."
            );

            ConsoleUI.showOption(1, "Extra Steak");
            ConsoleUI.showOption(2, "Extra Ham");
            ConsoleUI.showOption(3, "Extra Salami");
            ConsoleUI.showOption(4, "Extra Roast Beef");
            ConsoleUI.showOption(5, "Extra Chicken");
            ConsoleUI.showOption(6, "Extra Bacon");
            ConsoleUI.showOption(0, "No More Extra Meat");

            ConsoleUI.showDivider();
            ConsoleUI.showPrompt("Select extra meat: ");

            int choice = read.nextInt();

            if (choice == 0) {
                return;
            }

            String meat = switch (choice) {
                case 1 -> "Steak";
                case 2 -> "Ham";
                case 3 -> "Salami";
                case 4 -> "Roast Beef";
                case 5 -> "Chicken";
                case 6 -> "Bacon";
                default -> "";
            };

            if (meat.isEmpty()) {
                ConsoleUI.showError("Invalid meat choice.");
                i--;
                continue;
            }

            if (sandwich.addExtraMeat()) {
                sandwich.addTopping("Extra " + meat);
                ConsoleUI.showSuccess("Added Extra " + meat);
            }
        }
    }



    public static void chooseSignatureExtraCheese(
            Scanner read, Sandwich sandwich) {

        for (int i = 0; i < 2; i++) {

            ConsoleUI.showHeader("Add Extra Cheese");

            ConsoleUI.showInfo(
                    "You can add up to 2 extra cheese portions."
            );

            ConsoleUI.showOption(1, "Extra American");
            ConsoleUI.showOption(2, "Extra Provolone");
            ConsoleUI.showOption(3, "Extra Cheddar");
            ConsoleUI.showOption(4, "Extra Swiss");
            ConsoleUI.showOption(0, "No More Extra Cheese");

            ConsoleUI.showDivider();
            ConsoleUI.showPrompt("Select extra cheese: ");

            int choice = read.nextInt();

            if (choice == 0) {
                return;
            }

            String cheese = switch (choice) {
                case 1 -> "American";
                case 2 -> "Provolone";
                case 3 -> "Cheddar";
                case 4 -> "Swiss";
                default -> "";
            };

            if (cheese.isEmpty()) {
                ConsoleUI.showError("Invalid cheese choice.");
                i--;
                continue;
            }

            if (sandwich.addExtraCheese()) {
                sandwich.addTopping("Extra " + cheese);
                ConsoleUI.showSuccess("Added Extra " + cheese);
            }
        }
    }


    public static void chooseSandwichTopping(
            Scanner read, Sandwich sandwich) {

        int choice = -1;

        while (choice != 0) {

            ConsoleUI.showHeader("Customize Your Toppings");

            ConsoleUI.showInfo("All toppings are included!");

            ConsoleUI.showOption(1, "Lettuce");
            ConsoleUI.showOption(2, "Peppers");
            ConsoleUI.showOption(3, "Onions");
            ConsoleUI.showOption(4, "Tomatoes");
            ConsoleUI.showOption(5, "Jalapeños");
            ConsoleUI.showOption(6, "Cucumbers");
            ConsoleUI.showOption(7, "Pickles");
            ConsoleUI.showOption(8, "Guacamole");
            ConsoleUI.showOption(9, "Mushrooms");
            ConsoleUI.showOption(0, "Done Adding Toppings");

            ConsoleUI.showDivider();
            ConsoleUI.showPrompt("Select a topping: ");

            choice = read.nextInt();

            String topping = switch (choice) {
                case 1 -> "Lettuce";
                case 2 -> "Peppers";
                case 3 -> "Onions";
                case 4 -> "Tomatoes";
                case 5 -> "Jalapeños";
                case 6 -> "Cucumbers";
                case 7 -> "Pickles";
                case 8 -> "Guacamole";
                case 9 -> "Mushrooms";
                default -> "";
            };

            if (!topping.isEmpty()) {
                sandwich.addTopping(topping);
                ConsoleUI.showSuccess("Added " + topping);
            } else if (choice != 0) {
                ConsoleUI.showError("Invalid topping choice.");
            }
        }
    }



    public static String chooseSandwichSauce(Scanner read) {

        ConsoleUI.showHeader("Choose Your Sauce");

        ConsoleUI.showInfo("Add the perfect finishing touch!");

        ConsoleUI.showOption(1, "Mayo");
        ConsoleUI.showOption(2, "Mustard");
        ConsoleUI.showOption(3, "Ketchup");
        ConsoleUI.showOption(4, "Ranch");
        ConsoleUI.showOption(5, "Thousand Island");
        ConsoleUI.showOption(6, "Vinaigrette");
        ConsoleUI.showOption(0, "No Sauce");

        ConsoleUI.showDivider();
        ConsoleUI.showPrompt("Select your sauce: ");

        String sauce = switch (read.nextInt()) {
            case 1 -> "Mayo";
            case 2 -> "Mustard";
            case 3 -> "Ketchup";
            case 4 -> "Ranch";
            case 5 -> "Thousand Island";
            case 6 -> "Vinaigrette";
            default -> "No Sauce";
        };

        if (sauce.equals("No Sauce")) {
            ConsoleUI.showInfo("No additional sauce selected.");
        } else {
            ConsoleUI.showSuccess("Selected " + sauce);
        }

        return sauce;
    }


    public static void removeSandwichTopping(
            Scanner read, Sandwich sandwich) {

        int choice = -1;

        while (choice != 0) {

            ConsoleUI.showHeader("Remove a Topping");

            ConsoleUI.showInfo(
                    "Select an ingredient to remove from your sandwich."
            );

            if (sandwich.getToppings().isEmpty()) {
                ConsoleUI.showInfo("No toppings to remove.");
                return;
            }

            for (int i = 0; i < sandwich.getToppings().size(); i++) {
                ConsoleUI.showOption(
                        i + 1,
                        sandwich.getToppings().get(i)
                );
            }

            ConsoleUI.showOption(0, "Done Removing Toppings");

            ConsoleUI.showDivider();
            ConsoleUI.showPrompt("Select a topping to remove: ");

            choice = read.nextInt();

            if (choice >= 1
                    && choice <= sandwich.getToppings().size()) {

                String topping =
                        sandwich.getToppings().get(choice - 1);

                sandwich.removeTopping(topping);

                ConsoleUI.showSuccess("Removed: " + topping);

            } else if (choice != 0) {

                ConsoleUI.showError("Invalid topping choice.");
            }
        }
    }
}
