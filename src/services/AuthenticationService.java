package services;

import data.DataStore;
import models.User;

public class AuthenticationService {
    private DataStore dataStore;
    private User currentUser;

    public AuthenticationService() {
        this.dataStore = DataStore.getInstance();
    }

    public User login(String userId) {
        User user = dataStore.getUsers().get(userId);
        if (user != null) {
            currentUser = user;
            return user;
        }
        return null;
    }

    public void logout() {
        currentUser = null;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public boolean isAuthenticated() {
        return currentUser != null;
    }

    public boolean isLibrarian() {
        return isAuthenticated() && currentUser.isLibrarian();
    }
}
