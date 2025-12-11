package models;

import java.time.LocalDate;

public class Transaction {
    private String transactionId;
    private String bookIsbn;
    private String userId;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double fineAmount;

    public Transaction(String transactionId, String bookIsbn, String userId, LocalDate borrowDate, LocalDate dueDate) {
        this.transactionId = transactionId;
        this.bookIsbn = bookIsbn;
        this.userId = userId;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.returnDate = null; // Not returned yet
        this.fineAmount = 0.0;
    }

    // Getters and Setters
    public String getTransactionId() { return transactionId; }
    
    public String getBookIsbn() { return bookIsbn; }
    
    public String getUserId() { return userId; }
    
    public LocalDate getBorrowDate() { return borrowDate; }
    
    public LocalDate getDueDate() { return dueDate; }
    
    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
    
    public double getFineAmount() { return fineAmount; }
    public void setFineAmount(double fineAmount) { this.fineAmount = fineAmount; }
    
    public boolean isReturned() {
        return returnDate != null;
    }

    @Override
    public String toString() {
        return String.format("ID: %s | Book ISBN: %s | User ID: %s | Borrowed: %s | Due: %s | Returned: %s | Fine: $%.2f",
                transactionId, bookIsbn, userId, borrowDate, dueDate, 
                returnDate != null ? returnDate : "Pending", fineAmount);
    }
}
