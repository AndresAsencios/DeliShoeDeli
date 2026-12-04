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

        while (orderChoice != 0) {
            System.out.println("=== Order Screen ===");
            System.out.println("1) Add Sandwich");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Chips");
            System.out.println("4) Add Dessert");
            System.out.println("5) Checkout");
            System.out.println("0) Cancel Order");
            System.out.print("Enter your choice: ");
            orderChoice = read.nextInt();

            System.out.println("Order selection: " + orderChoice);
            if (orderChoice < 0 || orderChoice > 5) {
                System.out.println("Invalid option. Please select 0 through 5.");
            }
            switch (orderChoice) {
                case 1:
                    Sandwich selectedSandwich = showSandwichMenu(read);

                    if (selectedSandwich != null) {

                        if (selectedSandwich.getName().equals("Build Your Own Sandwich")) {
                            chooseSandwichMeat(read, selectedSandwich);
                            chooseSandwichCheese(read, selectedSandwich);
                        } else {
                            chooseSignatureExtraMeat(read, selectedSandwich);
                            chooseSignatureExtraCheese(read, selectedSandwich);
                        }
                        chooseSandwichTopping(read, selectedSandwich);

                        String selectedSauce = chooseSandwichSauce(read);

                        if (!selectedSauce.equals("No Sauce")) {
                            selectedSandwich.addTopping(selectedSauce);
                        }
                        removeSandwichTopping(read, selectedSandwich);

                        currentOrder.addSandwich(selectedSandwich);
                        currentOrder.addItem();

                        System.out.println("Added: " + selectedSandwich.getSize()
                                + "\" " + selectedSandwich.getName());
                        System.out.println("Bread: " + selectedSandwich.getBread());
                        System.out.println("Toppings: " + selectedSandwich.getToppings());
                        System.out.println("Items in order: " + currentOrder.getItemCount());
                    }
                    break;

                case 2:
                    Drink selectedDrink = chooseDrink(read);

                    if (selectedDrink != null) {
                        currentOrder.addDrink(selectedDrink);
                        currentOrder.addItem();

                        System.out.println("Added drink: "
                                + selectedDrink.getSize()
                                + " " + selectedDrink.getFlavor());

                        System.out.println("Items in order: "
                                + currentOrder.getItemCount());
                    }
                    break;

                case 3:
                    Chips selectedChips = chooseChips(read);

                    if (selectedChips != null) {
                        currentOrder.addChips(selectedChips);
                        currentOrder.addItem();

                        System.out.println("Added chips: "
                                + selectedChips.getType());

                        System.out.println("Items in order: "
                                + currentOrder.getItemCount());
                    }
                    break;

                case 4:
                    Dessert selectedDessert = chooseDessert(read);

                    if (selectedDessert != null) {
                        currentOrder.addDessert(selectedDessert);
                        currentOrder.addItem();

                        System.out.println("Added dessert: "
                                + selectedDessert.getName());

                        System.out.println("Items in order: "
                                + currentOrder.getItemCount());
                    }
                    break;
                case 5:
                    if (currentOrder.getItemCount() == 0) {
                        System.out.println("Your order is empty!");
                        System.out.println("Please add an item before checkout.");
                        break;
                    }

                    currentOrder.printItemPrices();
                    currentOrder.saveReceipt();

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
        System.out.println("9) Remsey's Full Stack");
        System.out.println("10) Build Your Own Sandwich");
        System.out.println("0) Back to Order Screen");
        int sandwichChoice = read.nextInt();
        if (sandwichChoice == 0) {
            System.out.println("Returning to Order Screen...");
            return null;
        }

        if (sandwichChoice < 1 || sandwichChoice > 10) {
            System.out.println("Invalid sandwich option. Please choose 0 through 10.");
            return null;
        }

        int selectedSize = chooseSandwichSize(read);
        String selectedBread = chooseSandwichBread(read);

        switch (sandwichChoice) {
            case 1:
                Sandwich banhMi = new Sandwich(
                        "Thuan's Tofu Bánh Mì",
                        selectedSize,
                        selectedBread
                );

                banhMi.addTopping("Tofu");
                banhMi.addTopping("Cucumbers");
                banhMi.addTopping("Jalapeños");
                banhMi.addTopping("Pickled Carrots");
                banhMi.addTopping("Daikon");
                banhMi.addTopping("Cilantro");
                banhMi.addTopping("Mayo");

                return banhMi;
            case 2:
                Sandwich halalChicken = new Sandwich(
                        "Sama's Halal Chicken Sandwich",
                        selectedSize,
                        selectedBread
                );

                halalChicken.addTopping("Chicken");
                halalChicken.addTopping("Lettuce");
                halalChicken.addTopping("Tomatoes");
                halalChicken.addTopping("Cucumbers");
                halalChicken.addTopping("Onions");
                halalChicken.addTopping("Mayo");

                return halalChicken;

            case 3:
                Sandwich brisket = new Sandwich(
                        "Andres' BBQ Beef Brisket Sandwich",
                        selectedSize,
                        selectedBread
                );

                brisket.addTopping("BBQ Beef Brisket");
                brisket.addTopping("Cheddar");
                brisket.addTopping("Onions");
                brisket.addTopping("Pickles");
                brisket.addTopping("BBQ Sauce");

                return brisket;
            case 4:
                Sandwich tocino = new Sandwich(
                        "Michael's Tocino Gamble Breakfast Sandwich",
                        selectedSize,
                        selectedBread
                );

                tocino.addTopping("Pork Tocino");
                tocino.addTopping("Egg");
                tocino.addTopping("Cheddar");
                tocino.addTopping("Onions");
                tocino.addTopping("Mayo");

                return tocino;
            case 5:
                Sandwich ronsSandwich = new Sandwich(
                        "Ron's Spicy Meat Lover's Sandwich",
                        selectedSize,
                        selectedBread
                );

                ronsSandwich.addTopping("Salami");
                ronsSandwich.addTopping("Ham");
                ronsSandwich.addTopping("Bacon");
                ronsSandwich.addTopping("Provolone");
                ronsSandwich.addTopping("Jalapeños");
                ronsSandwich.addTopping("Peppers");
                ronsSandwich.addTopping("Mustard");

                return ronsSandwich;

            case 6:
                Sandwich willsSandwich = new Sandwich(
                        "Will's Croissant Egg Sandwich",
                        selectedSize,
                        selectedBread
                );

                willsSandwich.addTopping("Egg");
                willsSandwich.addTopping("Bacon");
                willsSandwich.addTopping("Swiss");
                willsSandwich.addTopping("Mayo");

                return willsSandwich;
            case 7:
                Sandwich jofresSandwich = new Sandwich(
                        "Jofre's Cheese Steak Sandwich",
                        selectedSize,
                        selectedBread
                );

                jofresSandwich.addTopping("Steak");
                jofresSandwich.addTopping("Provolone");
                jofresSandwich.addTopping("Onions");
                jofresSandwich.addTopping("Peppers");
                jofresSandwich.addTopping("Mushrooms");
                jofresSandwich.addTopping("Mayo");

                return jofresSandwich;

            case 8:
                Sandwich jacksSandwich = new Sandwich(
                        "Jack's BOMBastic Buttered Grilled Cheese",
                        selectedSize,
                        selectedBread
                );

                jacksSandwich.addTopping("American");
                jacksSandwich.addTopping("Cheddar");
                jacksSandwich.addTopping("Swiss");
                jacksSandwich.addTopping("Butter");

                return jacksSandwich;

            case 9:
                Sandwich remseysSandwich = new Sandwich(
                        "Remsey's Full Stack",
                        selectedSize,
                        selectedBread
                );
                remseysSandwich.addTopping("Roast Beef");
                remseysSandwich.addTopping("Bacon");
                remseysSandwich.addTopping("Gouda");
                remseysSandwich.addTopping("Extra Gouda");
                remseysSandwich.addTopping("Caramelized Onions");
                remseysSandwich.addTopping("Lettuce");
                remseysSandwich.addTopping("Tomatoes");
                remseysSandwich.addTopping("Pickles");
                remseysSandwich.addTopping("Django's Special Sauce");

                return remseysSandwich;

            case 10:
                return new Sandwich("Build Your Own Sandwich", selectedSize, selectedBread);


            case 0:
                System.out.println("Returning to Order Screen...");
                return null;

            default:
                System.out.println("Invalid sandwich option. Please choose 0 through 10.");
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

    public static String chooseSandwichBread(Scanner read) {
        System.out.println("=== Choose Bread ===");
        System.out.println("1) White");
        System.out.println("2) Wheat");
        System.out.println("3) Rye");
        System.out.println("4) Wrap");
        System.out.print("Enter your choice: ");

        int breadChoice = read.nextInt();

        switch (breadChoice) {
            case 1:
                return "White";
            case 2:
                return "Wheat";
            case 3:
                return "Rye";
            case 4:
                return "Wrap";
            default:
                System.out.println("Invalid bread choice. Defaulting to White.");
                return "White";
        }
    }

    public static void chooseSandwichTopping(Scanner read, Sandwich sandwich) {

        int toppingChoice = -1;

        while (toppingChoice != 0) {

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

            toppingChoice = read.nextInt();

            switch (toppingChoice) {
                case 1:
                    sandwich.addTopping("Lettuce");
                    break;
                case 2:
                    sandwich.addTopping("Peppers");
                    break;
                case 3:
                    sandwich.addTopping("Onions");
                    break;
                case 4:
                    sandwich.addTopping("Tomatoes");
                    break;
                case 5:
                    sandwich.addTopping("Jalapeños");
                    break;
                case 6:
                    sandwich.addTopping("Cucumbers");
                    break;
                case 7:
                    sandwich.addTopping("Pickles");
                    break;
                case 8:
                    sandwich.addTopping("Guacamole");
                    break;
                case 9:
                    sandwich.addTopping("Mushrooms");
                    break;
                case 0:
                    System.out.println("Topping selection complete.");
                    break;
                default:
                    System.out.println("Invalid topping choice.");
            }
        }
    }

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

        int meatChoice = read.nextInt();
        String selectedMeat = "";

        switch (meatChoice) {
            case 1: selectedMeat = "Steak"; break;
            case 2: selectedMeat = "Ham"; break;
            case 3: selectedMeat = "Salami"; break;
            case 4: selectedMeat = "Roast Beef"; break;
            case 5: selectedMeat = "Chicken"; break;
            case 6: selectedMeat = "Bacon"; break;
            case 0: return;
            default:
                System.out.println("Invalid meat choice.");
                return;
        }

        sandwich.addTopping(selectedMeat);

        for (int i = 0; i < 2; i++) {
            System.out.print("Would you like extra meat? (yes/no): ");
            String answer = read.next();

            if (!answer.equalsIgnoreCase("yes")) {
                break;
            }

            if (sandwich.addExtraMeat()) {
                sandwich.addTopping("Extra " + selectedMeat);
                System.out.println("Added Extra " + selectedMeat);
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

        int cheeseChoice = read.nextInt();
        String selectedCheese = "";

        switch (cheeseChoice) {
            case 1: selectedCheese = "American"; break;
            case 2: selectedCheese = "Provolone"; break;
            case 3: selectedCheese = "Cheddar"; break;
            case 4: selectedCheese = "Swiss"; break;
            case 0: return;
            default:
                System.out.println("Invalid cheese choice.");
                return;
        }

        sandwich.addTopping(selectedCheese);

        for (int i = 0; i < 2; i++) {
            System.out.print("Would you like extra cheese? (yes/no): ");
            String answer = read.next();

            if (!answer.equalsIgnoreCase("yes")) {
                break;
            }

            if (sandwich.addExtraCheese()) {
                sandwich.addTopping("Extra " + selectedCheese);
                System.out.println("Added Extra " + selectedCheese);
            }
        }
    }

    private static String chooseSandwichSauce(Scanner read) {

        System.out.println("\nChoose a sauce:");
        System.out.println("1. Mayo");
        System.out.println("2. Mustard");
        System.out.println("3. Ketchup");
        System.out.println("4. Ranch");
        System.out.println("5. Thousand Island");
        System.out.println("6. Vinaigrette");
        System.out.println("0. No Sauce");

        System.out.print("Enter your choice: ");
        int choice = read.nextInt();

        return switch (choice) {
            case 1 -> "Mayo";
            case 2 -> "Mustard";
            case 3 -> "Ketchup";
            case 4 -> "Ranch";
            case 5 -> "Thousand Island";
            case 6 -> "Vinaigrette";
            default -> "No Sauce";
        };
    }

    private static void removeSandwichTopping(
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

    private static Drink chooseDrink(Scanner read) {

        System.out.println("=== Choose a Drink ===");
        System.out.println("1) Coke");
        System.out.println("2) Sprite");
        System.out.println("3) Shawn's Lua Lemonade");
        System.out.println("4) Zurick's Iced lavender Tea");

        System.out.println("0) Cancel");
        System.out.print("Enter your choice: ");

        int choice = read.nextInt();

        String flavor;

        switch (choice) {
            case 1:
                flavor = "Coke";
                break;
            case 2:
                flavor = "Sprite";
                break;
            case 3:
                flavor = "Shaun's Lua Lemonade";
                break;
            case 4:
                flavor = "Zurick's Iced lavender Tea";
                break;
            case 0:
                return null;
            default:
                System.out.println("Invalid drink choice.");
                return null;
        }

        String size = chooseDrinkSize(read);
        return new Drink(size, flavor);
    }

    private static String chooseDrinkSize(Scanner read) {

        System.out.println("=== Choose Drink Size ===");
        System.out.println("1) Small");
        System.out.println("2) Medium");
        System.out.println("3) Large");
        System.out.print("Enter your choice: ");

        int choice = read.nextInt();

        return switch (choice) {
            case 1 -> "Small";
            case 2 -> "Medium";
            case 3 -> "Large";
            default -> "Medium";
        };
    }

    private static Chips chooseChips(Scanner read) {

        System.out.println("=== Choose Chips ===");
        System.out.println("1) Plain");
        System.out.println("2) BBQ");
        System.out.println("3) Sour Cream & Onion");
        System.out.println("4) Salt & Vinegar");
        System.out.println("0) Cancel");
        System.out.print("Enter your choice: ");

        int choice = read.nextInt();

        ChipType type;

        switch (choice) {
            case 1:
                type = ChipType.PLAIN;
                break;
            case 2:
                type = ChipType.BBQ;
                break;
            case 3:
                type = ChipType.SOUR_CREAM_ONION;
                break;
            case 4:
                type = ChipType.SALT_VINEGAR;
                break;
            case 0:
                return null;
            default:
                System.out.println("Invalid chips choice.");
                return null;
        }

        return new Chips(type);
    }

    private static Dessert chooseDessert(Scanner read) {

        System.out.println("=== Choose Dessert ===");
        System.out.println("1) Alexis' Chocolate Chip Cookie");
        System.out.println("2) Hassieb's Baklava");
        System.out.println("3) Leo's Lemon Cake Slice");
        System.out.println("4) Fana's Himbasha");
        System.out.println("0) Cancel");
        System.out.print("Enter your choice: ");

        int choice = read.nextInt();

        String name;

        switch (choice) {
            case 1:
                return new Dessert(DessertType.ALEXIS_COOKIE);

            case 2:
                return new Dessert(DessertType.HASSIEBS_BAKLAVA);

            case 3:
                return new Dessert(DessertType.LEOS_LEMON_CAKE);

            case 4:
                return new Dessert(DessertType.FANAS_HIMBASHA);

            case 0:
                return null;

            default:
                System.out.println("Invalid dessert choice.");
                return null;
        }
    }
    public static void chooseSignatureExtraMeat(Scanner read, Sandwich sandwich) {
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

            String meat;

            switch (choice) {
                case 1: meat = "Steak"; break;
                case 2: meat = "Ham"; break;
                case 3: meat = "Salami"; break;
                case 4: meat = "Roast Beef"; break;
                case 5: meat = "Chicken"; break;
                case 6: meat = "Bacon"; break;
                case 0: return;
                default:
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
    public static void chooseSignatureExtraCheese(Scanner read, Sandwich sandwich) {
        System.out.println("=== Add Extra Cheese ===");
        System.out.println("1) American");
        System.out.println("2) Provolone");
        System.out.println("3) Cheddar");
        System.out.println("4) Swiss");
        System.out.println("0) No Extra Cheese");

        for (int i = 0; i < 2; i++) {
            System.out.print("Choose extra cheese: ");
            int choice = read.nextInt();

            String cheese;

            switch (choice) {
                case 1: cheese = "American"; break;
                case 2: cheese = "Provolone"; break;
                case 3: cheese = "Cheddar"; break;
                case 4: cheese = "Swiss"; break;
                case 0: return;
                default:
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
}