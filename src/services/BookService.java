package services;

import data.DataStore;
import models.Book;
import utils.ConsoleUI;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class BookService {
    private DataStore dataStore;

    public BookService() {
        this.dataStore = DataStore.getInstance();
    }

    public void addBook(Book book) {
        if (dataStore.getBooks().containsKey(book.getIsbn())) {
            ConsoleUI.printError("Book with ISBN " + book.getIsbn() + " already exists.");
            return;
        }
        dataStore.getBooks().put(book.getIsbn(), book);
        ConsoleUI.printSuccess("Book added successfully.");
    }

    public void updateBook(Book book) {
        if (!dataStore.getBooks().containsKey(book.getIsbn())) {
            ConsoleUI.printError("Book not found.");
            return;
        }
        dataStore.getBooks().put(book.getIsbn(), book);
        ConsoleUI.printSuccess("Book updated successfully.");
    }

    public void deleteBook(String isbn) {
        if (dataStore.getBooks().remove(isbn) != null) {
            ConsoleUI.printSuccess("Book deleted successfully.");
        } else {
            ConsoleUI.printError("Book not found.");
        }
    }

    public Book getBook(String isbn) {
        return dataStore.getBooks().get(isbn);
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(dataStore.getBooks().values());
    }

    public List<Book> searchBooks(String query) {
        String lowerQuery = query.toLowerCase();
        return dataStore.getBooks().values().stream()
                .filter(b -> b.getTitle().toLowerCase().contains(lowerQuery) ||
                        b.getAuthor().toLowerCase().contains(lowerQuery) ||
                        b.getIsbn().contains(query))
                .collect(Collectors.toList());
    }
}
