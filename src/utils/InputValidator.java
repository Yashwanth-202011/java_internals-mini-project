package utils;

public class InputValidator {

    public static boolean isValidIsbn(String isbn) {
        // Basic ISBN validation (can be enhanced)
        return isbn != null && isbn.matches("[0-9-]+") && isbn.length() >= 10;
    }

    public static boolean isValidEmail(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }

    public static boolean isPositiveNumber(double number) {
        return number >= 0;
    }

    public static boolean isValidYear(int year) {
        return year > 1000 && year <= java.time.Year.now().getValue();
    }
}
