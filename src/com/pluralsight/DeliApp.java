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
            } else if (choice == 0) {
                System.out.println("Thanks for visiting DeliShoeDeli!");
            } else {
                System.out.println("Invalid option. Please select 1 or 0.");
            }
        }
    }
}