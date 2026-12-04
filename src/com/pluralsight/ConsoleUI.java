
package com.pluralsight;

public class ConsoleUI {

    // Terminal colors
    public static final String RESET = "\u001B[0m";
    public static final String GOLD = "\u001B[33m";
    public static final String BLUE = "\u001B[36m";
    public static final String GREEN = "\u001B[32m";
    public static final String RED = "\u001B[31m";
    public static final String WHITE = "\u001B[37m";
    public static final String GRAY = "\u001B[90m";

    // Main application banner
    public static void showBanner() {
        System.out.println();
        System.out.println(GOLD +
                "╔══════════════════════════════════════╗");
        System.out.println(
                "║            DELISHOEDELI              ║");
        System.out.println(
                "║      FRESH BUILDS. BOLD BITES.       ║");
        System.out.println(
                "╚══════════════════════════════════════╝"
                        + RESET);
        System.out.println();
    }

    // Section heading
    public static void showHeader(String title) {
        System.out.println();
        System.out.println(BLUE +
                "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("  " + title.toUpperCase());
        System.out.println(
                "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
                        + RESET);
    }

    // Numbered menu option
    public static void showOption(int number, String label) {
        System.out.println(
                GOLD + "[" + number + "] " +
                        WHITE + label + RESET);
    }

    // Input prompt
    public static void showPrompt(String message) {
        System.out.print(
                GREEN + "› " + message + RESET);
    }

    // Success message
    public static void showSuccess(String message) {
        System.out.println(
                GREEN + "✓ " + message + RESET);
    }

    // Error message
    public static void showError(String message) {
        System.out.println(
                RED + "✗ " + message + RESET);
    }

    // General information message
    public static void showInfo(String message) {
        System.out.println(
                BLUE + "ℹ " + message + RESET);
    }

    // Decorative separator
    public static void showDivider() {
        System.out.println(
                GRAY +
                        "────────────────────────────────────────"
                        + RESET);
    }
}
