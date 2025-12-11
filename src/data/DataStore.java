package data;

import models.Book;
import models.Transaction;
import models.User;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataStore {
    private static DataStore instance;
    private Map<String, Book> books;
    private Map<String, User> users;
    private List<Transaction> transactions;

    private DataStore() {
        books = new HashMap<>();
        users = new HashMap<>();
        transactions = new ArrayList<>();
        initializeSampleData();
    }

    public static synchronized DataStore getInstance() {
        if (instance == null) {
            instance = new DataStore();
        }
        return instance;
    }

    private void initializeSampleData() {
        // Sample Users
        users.put("admin", new User("admin", "Admin User", "admin@library.com", "555-0101", "LIBRARIAN"));
        users.put("U001", new User("U001", "John Doe", "john@example.com", "555-0102", "MEMBER"));
        users.put("U002", new User("U002", "Jane Smith", "jane@example.com", "555-0103", "MEMBER"));

        // Sample Books
        books.put("978-0134685991", new Book("978-0134685991", "Effective Java", "Joshua Bloch", "Technology", 2018));
        books.put("978-0132350884", new Book("978-0132350884", "Clean Code", "Robert C. Martin", "Technology", 2008));
        books.put("978-0061120084", new Book("978-0061120084", "To Kill a Mockingbird", "Harper Lee", "Fiction", 1960));
        books.put("978-0451524935", new Book("978-0451524935", "1984", "George Orwell", "Fiction", 1949));
    }

    public Map<String, Book> getBooks() {
        return books;
    }

    public Map<String, User> getUsers() {
        return users;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }
}
