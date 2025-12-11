package services;

import data.DataStore;
import models.Book;
import models.Transaction;
import models.User;
import utils.ConsoleUI;
import utils.DateUtils;

import java.time.LocalDate;
import java.util.UUID;

public class TransactionService {
    private DataStore dataStore;
    private static final int LOAN_PERIOD_DAYS = 14;
    private static final double FINE_PER_DAY = 0.50;

    public TransactionService() {
        this.dataStore = DataStore.getInstance();
    }

    public void borrowBook(String isbn, String userId) {
        Book book = dataStore.getBooks().get(isbn);
        User user = dataStore.getUsers().get(userId);

        if (book == null) {
            ConsoleUI.printError("Book not found.");
            return;
        }
        if (user == null) {
            ConsoleUI.printError("User not found.");
            return;
        }
        if (!book.isAvailable()) {
            ConsoleUI.printError("Book is currently unavailable.");
            return;
        }

        book.setAvailable(false);
        String transactionId = UUID.randomUUID().toString();
        LocalDate now = LocalDate.now();
        LocalDate due = now.plusDays(LOAN_PERIOD_DAYS);

        Transaction transaction = new Transaction(transactionId, isbn, userId, now, due);
        dataStore.getTransactions().add(transaction);

        ConsoleUI.printSuccess("Book borrowed successfully. Due date: " + DateUtils.formatDate(due));
    }

    public void returnBook(String isbn, String userId) {
        Transaction activeTransaction = dataStore.getTransactions().stream()
                .filter(t -> t.getBookIsbn().equals(isbn) && t.getUserId().equals(userId) && !t.isReturned())
                .findFirst()
                .orElse(null);

        if (activeTransaction == null) {
            ConsoleUI.printError("No active transaction found for this book and user.");
            return;
        }

        Book book = dataStore.getBooks().get(isbn);
        if (book != null) {
            book.setAvailable(true);
        }

        LocalDate now = LocalDate.now();
        activeTransaction.setReturnDate(now);

        long overdueDays = DateUtils.daysBetween(activeTransaction.getDueDate(), now);
        if (overdueDays > 0) {
            double fine = overdueDays * FINE_PER_DAY;
            activeTransaction.setFineAmount(fine);
            ConsoleUI.printMessage("Book is overdue by " + overdueDays + " days.");
            ConsoleUI.printMessage("Fine incurred: $" + String.format("%.2f", fine));
        } else {
            ConsoleUI.printSuccess("Book returned on time.");
        }
    }
}
