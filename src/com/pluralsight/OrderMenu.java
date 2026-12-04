
package com.pluralsight;

import java.util.Scanner;

public class OrderMenu {

    public static void showOrderScreen(Scanner read) {
        Order currentOrder = new Order();

        System.out.println("Items in order: " + currentOrder.getItemCount());

        int orderChoice = -1;

        while (orderChoice != 0) {

            ConsoleUI.showHeader("Order Menu");

            ConsoleUI.showOption(1, "Build Your Sandwich");
            ConsoleUI.showOption(2, "Add a Drink");
            ConsoleUI.showOption(3, "Add Chips");
            ConsoleUI.showOption(4, "Add Dessert");
            ConsoleUI.showOption(5, "Checkout");
            ConsoleUI.showOption(0, "Cancel Order");

            ConsoleUI.showDivider();
            ConsoleUI.showPrompt("Enter your choice: ");


            orderChoice = read.nextInt();

            switch (orderChoice) {
                case 1:
                    Sandwich selectedSandwich =
                            SandwichMenu.showSandwichMenu(read);

                    if (selectedSandwich != null) {

                        if (selectedSandwich.getName()
                                .equals("Build Your Own Sandwich")) {

                            SandwichCustomizer.chooseSandwichMeat(
                                    read, selectedSandwich);

                            SandwichCustomizer.chooseSandwichCheese(
                                    read, selectedSandwich);

                        } else {

                            SandwichCustomizer.chooseSignatureExtraMeat(
                                    read, selectedSandwich);

                            SandwichCustomizer.chooseSignatureExtraCheese(
                                    read, selectedSandwich);
                        }

                        SandwichCustomizer.chooseSandwichTopping(
                                read, selectedSandwich);

                        String sauce =
                                SandwichCustomizer.chooseSandwichSauce(read);

                        if (!sauce.equals("No Sauce")) {
                            selectedSandwich.addTopping(sauce);
                        }

                        SandwichCustomizer.removeSandwichTopping(
                                read, selectedSandwich);

                        currentOrder.addSandwich(selectedSandwich);
                        currentOrder.addItem();

                        System.out.println("Added: "
                                + selectedSandwich.getSize()
                                + "\" "
                                + selectedSandwich.getName());

                        System.out.println("Items in order: "
                                + currentOrder.getItemCount());
                    }
                    break;

                case 2:
                    Drink drink = SideMenu.chooseDrink(read);

                    if (drink != null) {
                        currentOrder.addDrink(drink);
                        currentOrder.addItem();
                        System.out.println("Drink added!");
                    }
                    break;

                case 3:
                    Chips chips = SideMenu.chooseChips(read);

                    if (chips != null) {
                        currentOrder.addChips(chips);
                        currentOrder.addItem();
                        System.out.println("Chips added!");
                    }
                    break;

                case 4:
                    Dessert dessert = SideMenu.chooseDessert(read);

                    if (dessert != null) {
                        currentOrder.addDessert(dessert);
                        currentOrder.addItem();
                        System.out.println("Dessert added!");
                    }
                    break;

                case 5:
                    if (currentOrder.getItemCount() == 0) {
                        System.out.println("Your order is empty!");
                        break;
                    }

                    currentOrder.printItemPrices();
                    currentOrder.saveReceipt();

                    System.out.println("Completing order...");
                    return;

                case 0:
                    System.out.println("Order cancelled.");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}

