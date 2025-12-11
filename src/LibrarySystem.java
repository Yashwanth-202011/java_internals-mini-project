import models.Book;
import models.User;
import services.AuthenticationService;
import services.BookService;
import services.ReportService;
import services.TransactionService;
import utils.ConsoleUI;
import utils.InputValidator;

public class LibrarySystem {
    private AuthenticationService authService;
    private BookService bookService;
    private TransactionService transactionService;
    private ReportService reportService;
    private boolean running;

    public LibrarySystem() {
        this.authService = new AuthenticationService();
        this.bookService = new BookService();
        this.transactionService = new TransactionService();
        this.reportService = new ReportService();
        this.running = true;
    }

    public void start() {
        ConsoleUI.printHeader("Welcome to the Library Management System");

        while (running) {
            if (!authService.isAuthenticated()) {
                showLoginMenu();
            } else {
                if (authService.isLibrarian()) {
                    showLibrarianMenu();
                } else {
                    showMemberMenu();
                }
            }
        }
    }

    private void showLoginMenu() {
        System.out.println("\n1. Login");
        System.out.println("2. Exit");
        int choice = ConsoleUI.promptInt("Choose an option");

        switch (choice) {
            case 1:
                performLogin();
                break;
            case 2:
                running = false;
                ConsoleUI.printMessage("Goodbye!");
                break;
            default:
                ConsoleUI.printError("Invalid option.");
        }
    }

    private void performLogin() {
        String userId = ConsoleUI.promptString("Enter User ID (Try 'admin' or 'U001')");
        User user = authService.login(userId);
        if (user != null) {
            ConsoleUI.printSuccess("Welcome back, " + user.getName() + "!");
        } else {
            ConsoleUI.printError("Invalid User ID.");
        }
    }

    private void showLibrarianMenu() {
        ConsoleUI.printHeader("Librarian Menu");
        System.out.println("1. View All Books");
        System.out.println("2. Add New Book");
        System.out.println("3. Remove Book");
        System.out.println("4. Generate Overdue Report");
        System.out.println("5. View User Transactions");
        System.out.println("6. Logout");

        int choice = ConsoleUI.promptInt("Choose an option");
        switch (choice) {
            case 1:
                bookService.getAllBooks().forEach(System.out::println);
                ConsoleUI.pause();
                break;
            case 2:
                addNewBook();
                break;
            case 3:
                removeBook();
                break;
            case 4:
                reportService.generateOverdueReport();
                ConsoleUI.pause();
                break;
            case 5:
                String uid = ConsoleUI.promptString("Enter User ID");
                reportService.generateUserTransactionsReport(uid);
                ConsoleUI.pause();
                break;
            case 6:
                authService.logout();
                break;
            default:
                ConsoleUI.printError("Invalid option.");
        }
    }

    private void showMemberMenu() {
        ConsoleUI.printHeader("Member Menu");
        System.out.println("1. View All Books");
        System.out.println("2. Search Books");
        System.out.println("3. Borrow Book");
        System.out.println("4. Return Book");
        System.out.println("5. My Transaction History");
        System.out.println("6. Logout");

        int choice = ConsoleUI.promptInt("Choose an option");
        switch (choice) {
            case 1:
                bookService.getAllBooks().forEach(System.out::println);
                ConsoleUI.pause();
                break;
            case 2:
                String query = ConsoleUI.promptString("Enter search query");
                bookService.searchBooks(query).forEach(System.out::println);
                ConsoleUI.pause();
                break;
            case 3:
                borrowBook();
                break;
            case 4:
                returnBook();
                break;
            case 5:
                reportService.generateUserTransactionsReport(authService.getCurrentUser().getUserId());
                ConsoleUI.pause();
                break;
            case 6:
                authService.logout();
                break;
            default:
                ConsoleUI.printError("Invalid option.");
        }
    }

    private void addNewBook() {
        String isbn = ConsoleUI.promptString("Enter ISBN");
        if (!InputValidator.isValidIsbn(isbn)) {
            ConsoleUI.printError("Invalid ISBN format.");
            return;
        }
        String title = ConsoleUI.promptString("Enter Title");
        String author = ConsoleUI.promptString("Enter Author");
        String category = ConsoleUI.promptString("Enter Category");
        int year = ConsoleUI.promptInt("Enter Publication Year");

        if (!InputValidator.isValidYear(year)) {
            ConsoleUI.printError("Invalid Year.");
            return;
        }

        Book newBook = new Book(isbn, title, author, category, year);
        bookService.addBook(newBook);
        ConsoleUI.pause();
    }

    private void removeBook() {
        String isbn = ConsoleUI.promptString("Enter ISBN of book to remove");
        bookService.deleteBook(isbn);
        ConsoleUI.pause();
    }

    private void borrowBook() {
        String isbn = ConsoleUI.promptString("Enter ISBN to borrow");
        transactionService.borrowBook(isbn, authService.getCurrentUser().getUserId());
        ConsoleUI.pause();
    }

    private void returnBook() {
        String isbn = ConsoleUI.promptString("Enter ISBN to return");
        transactionService.returnBook(isbn, authService.getCurrentUser().getUserId());
        ConsoleUI.pause();
    }
}
