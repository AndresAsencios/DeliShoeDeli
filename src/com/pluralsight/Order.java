package com.pluralsight;

import java.util.ArrayList;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Order {

    private int itemCount = 0;

    private ArrayList<Sandwich> sandwiches = new ArrayList<>();
    private ArrayList<Drink> drinks = new ArrayList<>();
    private ArrayList<Chips> chips = new ArrayList<>();
    private ArrayList<Dessert> desserts = new ArrayList<>();
    private ArrayList<PricedItem> pricedItems = new ArrayList<>();

    public void addPricedItem(PricedItem item) {
        pricedItems.add(item);
    }
    public double getTotalPrice() {

        return pricedItems.stream()
                .mapToDouble(PricedItem::getPrice)
                .sum();
    }

    public void addItem() {
        itemCount++;
    }

    public int getItemCount() {
        return itemCount;
    }

    public void addSandwich(Sandwich sandwichName) {
        sandwiches.add(sandwichName);
        addPricedItem(sandwichName);
    }
    public int getSandwichCount() {
        return (int) pricedItems.stream()
                .filter(item -> item instanceof Sandwich)
                .count();
    }
    public Sandwich getSandwich(int index) {
        return sandwiches.get(index);
    }
    public void addDrink(Drink drink) {
        drinks.add(drink);
        addPricedItem(drink);
    }
    public void addChips(Chips selectedChips) {
        chips.add(selectedChips);
        addPricedItem(selectedChips);
    }

    public void addDessert(Dessert selectedDessert) {
        desserts.add(selectedDessert);
        addPricedItem(selectedDessert);
    }

    public void printItemPrices() {

        ConsoleUI.showHeader("DeliShoeDeli Receipt");

        // Stream 1: Sandwiches
        sandwiches.stream().forEach(sandwich -> {

            System.out.printf(
                    "%d\" %s - $%.2f%n",
                    sandwich.getSize(),
                    sandwich.getName(),
                    sandwich.getPrice()
            );

            System.out.println(
                    "Bread: " + sandwich.getBread()
            );

            System.out.println(
                    "Toppings: " + sandwich.getToppings()
            );
            System.out.println(
                    "Toasted: " + (sandwich.isToasted() ? "Yes" : "No")
            );
        });

        // Stream 2: Drinks
        drinks.stream().forEach(drink ->
                System.out.printf(
                        "%s %s - $%.2f%n",
                        drink.getSize(),
                        drink.getFlavor(),
                        drink.getPrice()
                )
        );

        // Stream 3: Chips
        chips.stream().forEach(chip ->
                System.out.printf(
                        "Chips (%s) - $%.2f%n",
                        chip.getType(),
                        chip.getPrice()
                )
        );

        // Stream 4: Desserts
        desserts.stream().forEach(dessert ->
                System.out.printf(
                        "%s - $%.2f%n",
                        dessert.getName(),
                        dessert.getPrice()
                )
        );

        ConsoleUI.showDivider();

        System.out.printf(
                "TOTAL: $%.2f%n",
                getTotalPrice()
        );

        ConsoleUI.showSuccess("Thank you for your order!");
    }

    public void saveReceipt() {
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));

        Path receiptFolder = Path.of("receipts");

        Path receiptFile = receiptFolder.resolve(
                timestamp + ".txt"
        );

        StringBuilder receipt = new StringBuilder();

        receipt.append("========== DELISHOEDELI RECEIPT ==========\n");

        for (Sandwich sandwich : sandwiches) {
            receipt.append(String.format(
                    "%d\" %s - $%.2f%n",
                    sandwich.getSize(),
                    sandwich.getName(),
                    sandwich.getPrice()
            ));

            receipt.append("Bread: ").append(sandwich.getBread()).append("\n");
            receipt.append("Toppings: ").append(sandwich.getToppings()).append("\n");
            receipt.append("Toasted: ")
                    .append(sandwich.isToasted() ? "Yes" : "No")
                    .append("\n");
        }

        for (Drink drink : drinks) {
            receipt.append(String.format(
                    "%s %s - $%.2f%n",
                    drink.getSize(),
                    drink.getFlavor(),
                    drink.getPrice()
            ));
        }

        for (Chips chip : chips) {
            receipt.append(String.format(
                    "Chips (%s) - $%.2f%n",
                    chip.getType(),
                    chip.getPrice()
            ));
        }

        for (Dessert dessert : desserts) {
            receipt.append(String.format(
                    "%s - $%.2f%n",
                    dessert.getName(),
                    dessert.getPrice()
            ));
        }

        receipt.append("------------------------------------------\n");
        receipt.append(String.format("TOTAL: $%.2f%n", getTotalPrice()));
        receipt.append("==========================================\n");

        try {
            Files.createDirectories(receiptFolder);
            Files.writeString(receiptFile, receipt.toString());

            ConsoleUI.showDivider();
            ConsoleUI.showSuccess("Receipt saved successfully!");

            ConsoleUI.showInfo(
                    "Location: " + receiptFile.toAbsolutePath()
            );

        } catch (IOException e) {
            ConsoleUI.showError(
                    "Unable to save receipt: " + e.getMessage()
            );
        }
    }
}

