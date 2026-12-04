
package com.pluralsight;

import java.util.Scanner;

public class SandwichCustomizer {

    public static void chooseSandwichMeat(Scanner read, Sandwich sandwich) {
        System.out.println("=== Choose a Meat ===");
        System.out.println("1) Steak");
        System.out.println("2) Ham");
        System.out.println("3) Salami");
        System.out.println("4) Roast Beef");
        System.out.println("5) Chicken");
        System.out.println("6) Bacon");
        System.out.println("0) No Meat");
        System.out.print("Enter your choice: ");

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

    public static void chooseSandwichCheese(Scanner read, Sandwich sandwich) {
        System.out.println("=== Choose a Cheese ===");
        System.out.println("1) American");
        System.out.println("2) Provolone");
        System.out.println("3) Cheddar");
        System.out.println("4) Swiss");
        System.out.println("0) No Cheese");
        System.out.print("Enter your choice: ");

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

        for (int i = 0; i < 2; i++) {
            System.out.print("Would you like extra cheese? (yes/no): ");

            if (!read.next().equalsIgnoreCase("yes")) {
                break;
            }

            if (sandwich.addExtraCheese()) {
                sandwich.addTopping("Extra " + cheese);
                System.out.println("Added Extra " + cheese);
            }
        }
    }

    public static void chooseSignatureExtraMeat(
            Scanner read, Sandwich sandwich) {

        System.out.println("=== Add Extra Meat ===");
        System.out.println("1) Steak");
        System.out.println("2) Ham");
        System.out.println("3) Salami");
        System.out.println("4) Roast Beef");
        System.out.println("5) Chicken");
        System.out.println("6) Bacon");
        System.out.println("0) No Extra Meat");

        for (int i = 0; i < 2; i++) {
            System.out.print("Choose extra meat: ");
            int choice = read.nextInt();

            String meat = switch (choice) {
                case 1 -> "Steak";
                case 2 -> "Ham";
                case 3 -> "Salami";
                case 4 -> "Roast Beef";
                case 5 -> "Chicken";
                case 6 -> "Bacon";
                default -> "";
            };

            if (choice == 0) {
                return;
            }

            if (meat.isEmpty()) {
                System.out.println("Invalid choice.");
                i--;
                continue;
            }

            if (sandwich.addExtraMeat()) {
                sandwich.addTopping("Extra " + meat);
                System.out.println("Added Extra " + meat);
            }
        }
    }

    public static void chooseSignatureExtraCheese(
            Scanner read, Sandwich sandwich) {

        System.out.println("=== Add Extra Cheese ===");
        System.out.println("1) American");
        System.out.println("2) Provolone");
        System.out.println("3) Cheddar");
        System.out.println("4) Swiss");
        System.out.println("0) No Extra Cheese");

        for (int i = 0; i < 2; i++) {
            System.out.print("Choose extra cheese: ");
            int choice = read.nextInt();

            String cheese = switch (choice) {
                case 1 -> "American";
                case 2 -> "Provolone";
                case 3 -> "Cheddar";
                case 4 -> "Swiss";
                default -> "";
            };

            if (choice == 0) {
                return;
            }

            if (cheese.isEmpty()) {
                System.out.println("Invalid choice.");
                i--;
                continue;
            }

            if (sandwich.addExtraCheese()) {
                sandwich.addTopping("Extra " + cheese);
                System.out.println("Added Extra " + cheese);
            }
        }
    }

    public static void chooseSandwichTopping(
            Scanner read, Sandwich sandwich) {

        int choice = -1;

        while (choice != 0) {
            System.out.println("=== Choose a Topping ===");
            System.out.println("1) Lettuce");
            System.out.println("2) Peppers");
            System.out.println("3) Onions");
            System.out.println("4) Tomatoes");
            System.out.println("5) Jalapeños");
            System.out.println("6) Cucumbers");
            System.out.println("7) Pickles");
            System.out.println("8) Guacamole");
            System.out.println("9) Mushrooms");
            System.out.println("0) Done adding toppings");
            System.out.print("Enter your choice: ");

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
            } else if (choice != 0) {
                System.out.println("Invalid topping choice.");
            }
        }
    }

    public static String chooseSandwichSauce(Scanner read) {
        System.out.println("=== Choose a Sauce ===");
        System.out.println("1) Mayo");
        System.out.println("2) Mustard");
        System.out.println("3) Ketchup");
        System.out.println("4) Ranch");
        System.out.println("5) Thousand Island");
        System.out.println("6) Vinaigrette");
        System.out.println("0) No Sauce");
        System.out.print("Enter your choice: ");

        return switch (read.nextInt()) {
            case 1 -> "Mayo";
            case 2 -> "Mustard";
            case 3 -> "Ketchup";
            case 4 -> "Ranch";
            case 5 -> "Thousand Island";
            case 6 -> "Vinaigrette";
            default -> "No Sauce";
        };
    }

    public static void removeSandwichTopping(
            Scanner read, Sandwich sandwich) {

        int choice = -1;

        while (choice != 0) {
            System.out.println("=== Remove a Topping ===");

            for (int i = 0; i < sandwich.getToppings().size(); i++) {
                System.out.println(
                        (i + 1) + ") " + sandwich.getToppings().get(i)
                );
            }

            System.out.println("0) Done removing toppings");
            System.out.print("Enter your choice: ");

            choice = read.nextInt();

            if (choice >= 1 && choice <= sandwich.getToppings().size()) {
                String topping = sandwich.getToppings().get(choice - 1);
                sandwich.removeTopping(topping);
                System.out.println("Removed: " + topping);
            } else if (choice != 0) {
                System.out.println("Invalid topping choice.");
            }
        }
    }
}
