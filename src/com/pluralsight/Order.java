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

        double total = 0;

        for (PricedItem item : pricedItems) {
            total += item.getPrice();
        }

        return total;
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
        return sandwiches.size();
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

        System.out.println("========== DELISHOEDELI RECEIPT ==========");

        for (Sandwich sandwich : sandwiches) {
            System.out.printf(
                    "%d\" %s - $%.2f%n",
                    sandwich.getSize(),
                    sandwich.getName(),
                    sandwich.getPrice()
            );

            System.out.println("Bread: " + sandwich.getBread());
            System.out.println("Toppings: " + sandwich.getToppings());
        }

        for (Drink drink : drinks) {
            System.out.printf(
                    "%s %s - $%.2f%n",
                    drink.getSize(),
                    drink.getFlavor(),
                    drink.getPrice()
            );
        }

        for (Chips chip : chips) {
            System.out.printf(
                    "Chips (%s) - $%.2f%n",
                    chip.getType(),
                    chip.getPrice()
            );
        }

        for (Dessert dessert : desserts) {
            System.out.printf(
                    "%s - $%.2f%n",
                    dessert.getName(),
                    dessert.getPrice()
            );
        }

        System.out.println("------------------------------------------");

        System.out.printf("TOTAL: $%.2f%n", getTotalPrice());

        System.out.println("==========================================");
    }
    public void saveReceipt() {
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss-SSS"));

        Path receiptFolder = Path.of("receipts");
        Path receiptFile = receiptFolder.resolve(
                "receipt-" + timestamp + "-" + System.nanoTime() + ".txt"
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

            System.out.println("Receipt saved to: "
                    + receiptFile.toAbsolutePath());

        } catch (IOException e) {
            System.out.println("Unable to save receipt: " + e.getMessage());
        }
    }
}

