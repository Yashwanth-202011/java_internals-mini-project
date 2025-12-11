package services;

import data.DataStore;
import models.Book;
import models.Transaction;
import utils.ConsoleUI;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class ReportService {
    private DataStore dataStore;

    public ReportService() {
        this.dataStore = DataStore.getInstance();
    }

    public void generateOverdueReport() {
        ConsoleUI.printHeader("Overdue Books Report");
        LocalDate now = LocalDate.now();
        List<Transaction> overdueTransactions = dataStore.getTransactions().stream()
                .filter(t -> !t.isReturned() && t.getDueDate().isBefore(now))
                .collect(Collectors.toList());

        if (overdueTransactions.isEmpty()) {
            ConsoleUI.printMessage("No overdue books found.");
        } else {
            overdueTransactions.forEach(t -> {
                Book book = dataStore.getBooks().get(t.getBookIsbn());
                String bookTitle = (book != null) ? book.getTitle() : "Unknown Book";
                System.out.println(t.toString() + " | Title: " + bookTitle);
            });
        }
    }

    public void generateBooksReport() {
        ConsoleUI.printHeader("All Books Report");
        dataStore.getBooks().values().forEach(System.out::println);
    }

    public void generateUserTransactionsReport(String userId) {
        ConsoleUI.printHeader("Transaction History for User: " + userId);
        List<Transaction> userTransactions = dataStore.getTransactions().stream()
                .filter(t -> t.getUserId().equals(userId))
                .collect(Collectors.toList());

        if (userTransactions.isEmpty()) {
            ConsoleUI.printMessage("No transactions found for this user.");
        } else {
            userTransactions.forEach(System.out::println);
        }
    }
}
