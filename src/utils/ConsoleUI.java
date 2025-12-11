package utils;

import java.util.Scanner;

public class ConsoleUI {
    private static Scanner scanner = new Scanner(System.in);

    public static void printHeader(String title) {
        System.out.println("\n========================================");
        System.out.println("  " + title.toUpperCase());
        System.out.println("========================================");
    }

    public static void printDivider() {
        System.out.println("----------------------------------------");
    }

    public static void printMessage(String message) {
        System.out.println(">> " + message);
    }

    public static void printError(String error) {
        System.out.println("!! ERROR: " + error);
    }

    public static void printSuccess(String success) {
        System.out.println("++ SUCCESS: " + success);
    }

    public static String promptString(String prompt) {
        System.out.print(prompt + ": ");
        return scanner.nextLine().trim();
    }

    public static int promptInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt + ": ");
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                printError("Invalid number. Please try again.");
            }
        }
    }

    public static double promptDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt + ": ");
                String input = scanner.nextLine().trim();
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                printError("Invalid amount. Please try again.");
            }
        }
    }

    public static void pause() {
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }
}
