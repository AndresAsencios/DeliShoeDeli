# 🥪 DeliShoeDeli

### A Java Console-Based Sandwich Ordering System

## 📖 Project Description

**DeliShoeDeli** is a Java console-based Point of Sale (POS) application developed for Capstone 2.

The application allows customers to create customized sandwiches, select signature sandwiches, add drinks and sides, and complete orders through an interactive terminal interface.

DeliShoeDeli was developed using **Object-Oriented Programming (OOP)** principles, with separate classes responsible for sandwich customization, order management, pricing, and receipt generation.

The application also features a colorful terminal interface, Java Streams, automated pricing, and timestamped receipt generation.

## 🎥 Project Video Demonstration

Watch my DeliShoeDeli capstone project demonstration using Screencastify.

The video provides a walkthrough of the application and its ordering functionality.

### [▶️ Watch the DeliShoeDeli Video Demonstration](https://app.screencastify.com/watch/s3oeV3oWvEYBjC5dY0LQ)
## 🎥 DeliShoeDeli Demo

## 🎥 DeliShoeDeli Demo

![DeliShoeDeli Demo](Images/Animation.gif)

## ✨ Application Features

### 🥪 Sandwich Ordering

- Choose from nine signature sandwiches.
- Build a fully customized sandwich.
- Select a 4-inch, 8-inch, or 12-inch sandwich.
- Choose white, wheat, rye, or wrap.
- Add meats, cheeses, vegetables, and sauces.
- Add extra meat and cheese for an additional charge.
- Remove unwanted toppings.
- Choose whether the sandwich is toasted.

### 🥤 Drinks, Chips, and Desserts

- Select drinks by flavor and size.
- Choose from multiple chip flavors.
- Add specialty desserts.

### 🛒 Order Management

- Create a new customer order.
- Add multiple items to an order.
- Track the number of items ordered.
- Automatically calculate order totals.
- Review order details before checkout.
- Confirm or cancel an order.

### 🧾 Receipt Generation

- Display an itemized receipt at checkout.
- Show sandwich names, sizes, bread, toppings, and toasted status.
- Display individual item prices and the total order cost.
- Generate timestamped receipt filenames.
- Save confirmed orders as text files inside a `receipts` folder.

### 🎨 Modern Terminal Interface

- Color-coded console menus using ANSI escape codes.
- Consistent menu headers and dividers.
- Success, error, and informational messages.
- Reusable interface formatting through the `ConsoleUI` class.

## 🛠️ Technologies Used

- **Java** — Application development
- **IntelliJ IDEA** — Integrated Development Environment
- **Git** — Version control
- **GitHub** — Source code repository
- **Java Collections** — Managing ordered items
- **Java Streams** — Processing collections and calculating totals
- **Java NIO** — Creating directories and saving receipts

## 🧠 Object-Oriented Programming Concepts

DeliShoeDeli demonstrates several OOP concepts through its class structure.

### Encapsulation

Classes store their data in private fields and provide public methods to access or modify that data.

For example, the `Sandwich` class manages sandwich size, bread, toppings, toasted status, and pricing.

### Interfaces and Polymorphism

The `PricedItem` interface provides a shared pricing method for different products.

Classes such as `Sandwich`, `Drink`, `Chips`, and `Dessert` can be processed through the common `PricedItem` type.

### Separation of Responsibilities

The application is organized into multiple classes to make the code easier to read, maintain, and extend.

| Class | Responsibility |
|---|---|
| `DeliApp` | Starts the application and displays the home menu |
| `OrderMenu` | Manages customer orders and checkout |
| `SandwichMenu` | Displays signature and custom sandwich options |
| `SandwichCustomizer` | Handles toppings, extras, and sauces |
| `SideMenu` | Handles drinks, chips, and desserts |
| `Sandwich` | Stores sandwich details and calculates pricing |
| `Order` | Stores purchased items, calculates totals, and saves receipts |
| `Drink` | Represents a drink |
| `Chips` | Represents a chip selection |
| `Dessert` | Represents a dessert |
| `PricedItem` | Defines shared pricing behavior |
| `ConsoleUI` | Provides reusable terminal styling |

## 🌊 Java Streams

Java Streams are used to process collections in the `Order` class.

The application demonstrates:

- **`stream()`** — Creates a Stream from a collection.
- **`mapToDouble()`** — Extracts prices from purchased items.
- **`sum()`** — Calculates the total cost of an order.
- **`filter()`** — Selects items matching a condition.
- **`count()`** — Counts matching items.
- **`forEach()`** — Processes items for receipt display.

Example:

```java
public double getTotalPrice() {
    return pricedItems.stream()
            .mapToDouble(PricedItem::getPrice)
            .sum();
}
```

This allows the application to calculate the total price of all purchased items using a Stream.

## 📂 Receipt File Handling

DeliShoeDeli uses Java's file-handling functionality to save completed orders.

The application uses:

- `LocalDateTime` to retrieve the current date and time.
- `DateTimeFormatter` to format timestamps.
- `Path` to manage receipt file locations.
- `Files.createDirectories()` to create the receipts directory.
- `Files.writeString()` to save receipt contents.

Receipt files are stored in the `receipts` folder.

Example filename:

```text
20261204-143025.txt
```

## ▶️ How to Run the Application

1. Clone or download the DeliShoeDeli GitHub repository.
2. Open the project in IntelliJ IDEA.
3. Configure a compatible Java JDK.
4. Navigate to the `com.pluralsight` package.
5. Locate `DeliApp.java`.
6. Run the `main()` method.
7. Follow the console prompts to create an order.

## 🧭 Application Workflow

```text
DeliShoeDeli
    |
    +-- Home Screen
          |
          +-- New Order
          |     |
          |     +-- Add Sandwich
          |     |      |
          |     |      +-- Signature Sandwich
          |     |      +-- Build Your Own
          |     |      +-- Select Size and Bread
          |     |      +-- Customize Toppings
          |     |      +-- Choose Sauce
          |     |      +-- Toasted Selection
          |     |
          |     +-- Add Drink
          |     +-- Add Chips
          |     +-- Add Dessert
          |     |
          |     +-- Checkout
          |            |
          |            +-- Review Order
          |            +-- Confirm Order
          |            |      |
          |            |      +-- Save Receipt
          |            |
          |            +-- Cancel Order
          |
          +-- Exit
```

## 📸 Application Screenshots

Screenshots of the application can be added here to demonstrate the console interface and ordering process.

Suggested screenshots include:

- Home Screen
- Signature Sandwich Menu
- Sandwich Customization
- Toasted Sandwich Selection
- Checkout Screen
- Generated Receipt

## 📐 Class Diagram

The project uses multiple classes and interfaces to separate responsibilities and demonstrate object-oriented design.

The UML class diagram should be included in the repository to illustrate the relationships between these classes.

## 🚀 Future Improvements

Potential enhancements include:

- A graphical user interface (GUI).
- Online ordering functionality.
- Customer accounts and saved orders.
- Inventory tracking.
- Persistent order history.
- Additional payment options.

## 🎓 Project Information

**Project:** Capstone 2 — Sandwich Shop Application  
**Application Name:** DeliShoeDeli  
**Programming Language:** Java  
**IDE:** IntelliJ IDEA  
**Version Control:** Git and GitHub

Developed as a Java programming capstone project to demonstrate object-oriented design, Java collections, Streams, console interaction, and file handling.
