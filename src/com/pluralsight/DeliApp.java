package com.pluralsight;

import java.util.Scanner;

public class DeliApp {

    public static void main(String[] args) {

        Scanner read = new Scanner(System.in);
        int choice = -1;

        // Display the DeliShoeDeli welcome banner
        ConsoleUI.showBanner();

        while (choice != 0) {

            ConsoleUI.showHeader("Main Menu");

            ConsoleUI.showOption(1, "Start New Order");
            ConsoleUI.showOption(0, "Exit Application");

            ConsoleUI.showDivider();
            ConsoleUI.showPrompt("Enter your choice: ");

            choice = read.nextInt();

            switch (choice) {

                case 1:
                    ConsoleUI.showSuccess("Starting your order!");
                    OrderMenu.showOrderScreen(read);
                    break;

                case 0:
                    ConsoleUI.showSuccess(
                            "Thanks for visiting DeliShoeDeli!"
                    );
                    break;

                default:
                    ConsoleUI.showError(
                            "Invalid option. Please select 1 or 0."
                    );
            }
        }

        read.close();
    }
}
