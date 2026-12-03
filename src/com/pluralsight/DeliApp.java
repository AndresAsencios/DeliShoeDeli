package com.pluralsight;
import java.util.Scanner;

public class DeliApp {

    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);

        int choice = -1;
        while (choice != 0) {
            System.out.println("Welcome to DeliShoeDeli!");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            choice = read.nextInt();
            System.out.println("You selected: " + choice);


            if (choice == 1) {
                System.out.println("Starting the order...");
                showOrderScreen(read);
            } else if (choice == 0) {
                System.out.println("Thanks for visiting DeliShoeDeli!");
            } else {
                System.out.println("Invalid option. Please select 1 or 0.");
            }
        }
    }

    public static void showOrderScreen(Scanner read) {
        Order currentOrder = new Order();

        System.out.println("Items in order: " + currentOrder.getItemCount());
        int orderChoice = -1;

        while (orderChoice != 0){
            System.out.println("=== Order Screen ===");
            System.out.println("1) Add Sandwich");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Chips");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.print("Enter your choice: ");
            orderChoice = read.nextInt();

            System.out.println("Order selection: " + orderChoice);
            if (orderChoice < 0 || orderChoice > 4) {
                System.out.println("Invalid option. Please select 0 through 4.");
            }
            switch (orderChoice) {
                case 1:
                    Sandwich selectedSandwich = showSandwichMenu(read);

                    if(selectedSandwich != null) {
                        currentOrder.addSandwich(selectedSandwich);
                        currentOrder.addItem();

                        System.out.println("Added: " + selectedSandwich.getSize()
                                + "\" " + selectedSandwich.getName());
                        System.out.println("Items in order: " + currentOrder.getItemCount());
                    }
                    break;

                case 2:
                    System.out.println("Opening drink selection...");
                    break;

                case 3:
                    System.out.println("Opening chips selection...");
                    break;

                case 4:
                    System.out.println("Completing order...");
                    return;

            }
        }
    }
    public static Sandwich showSandwichMenu(Scanner read) {
        System.out.println("=== Sandwich Menu ===");
        System.out.println("1) Thuan's Tofu Bánh Mì");
        System.out.println("2) Sama's Halal Chicken Sandwich");
        System.out.println("3) Andres' BBQ Beef Brisket Sandwich");
        System.out.println("4) Michael's Tocino Gamble Breakfast Sandwich");
        System.out.println("5) Ron's Spicy Meat Lover's Sandwich");
        System.out.println("6) Will's Croissant Egg Sandwich");
        System.out.println("7) Jofre's Cheese Steak Sandwich");
        System.out.println("8) Jack's Bombastic Buttered Grilled Cheese");
        System.out.println("9) Build Your Own Sandwich");
        System.out.println("0) Back to Order Screen");
        int sandwichChoice = read.nextInt();
        if (sandwichChoice == 0) {
            System.out.println("Returning to Order Screen...");
            return null;
        }

        if (sandwichChoice < 1 || sandwichChoice > 9) {
            System.out.println("Invalid sandwich option. Please choose 0 through 9.");
            return null;
        }

        int selectedSize = chooseSandwichSize(read);

        switch (sandwichChoice) {
            case 1:
                return new Sandwich("Thuan's Tofu Bánh Mì", selectedSize, "Wheat");

            case 2:
                return new Sandwich("Sama's Halal Chicken Sandwich", selectedSize, "Wheat");

            case 3:
                return new Sandwich("Andres' BBQ Beef Brisket Sandwich", selectedSize, "Wheat");

            case 4:
                return new Sandwich("Michael's Tocino Gamble Breakfast Sandwich", selectedSize, "Wheat");

            case 5:
                return new Sandwich("Ron's Spicy Meat Lover's Sandwich", selectedSize, "Wheat");

            case 6:
                return new Sandwich("Will's Croissant Egg Sandwich", selectedSize, "Wheat");

            case 7:
                return new Sandwich("Jofre's Cheese Steak Sandwich", selectedSize, "Wheat");

            case 8:
                return new Sandwich("Jack's Bombastic Buttered Grilled Cheese", selectedSize, "Wheat");

            case 9:
                return new Sandwich("Build Your Own Sandwich", selectedSize, "Wheat");

            case 0:
                System.out.println("Returning to Order Screen...");
                return null;

            default:
                System.out.println("Invalid sandwich option. Please choose 0 through 9.");
                return null;
        }
    }
    public static int chooseSandwichSize(Scanner read) {
        System.out.println("=== Choose Sandwich Size ===");
        System.out.println("1) 4 inch");
        System.out.println("2) 8 inch");
        System.out.println("3) 12 inch");
        System.out.print("Enter your choice: ");

        int sizeChoice = read.nextInt();

        switch (sizeChoice) {
            case 1:
                return 4;
            case 2:
                return 8;
            case 3:
                return 12;
            default:
                System.out.println("Invalid size. Defaulting to 8 inches.");
                return 8;
        }
    }
}