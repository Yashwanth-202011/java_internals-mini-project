package models;

public class User {
    private String userId;
    private String name;
    private String email;
    private String phoneNumber;
    private String role; // "LIBRARIAN" or "MEMBER"

    public User(String userId, String name, String email, String phoneNumber, String role) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.role = role;
    }

    // Getters and Setters
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public boolean isLibrarian() {
        return "LIBRARIAN".equalsIgnoreCase(role);
    }

    @Override
    public String toString() {
        return String.format("ID: %s | Name: %s | Role: %s | Email: %s", userId, name, role, email);
    }
}
