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
                    currentOrder.addItem();
                    System.out.println("Sandwich placeholder added!");
                    System.out.println("Items in order: " + currentOrder.getItemCount());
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
}