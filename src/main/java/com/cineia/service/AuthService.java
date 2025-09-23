package com.cineia.service;

import com.cineia.model.User;
import com.cineia.persistence.JsonDAO;
import com.cineia.utils.Validations;

import java.util.List;
import java.util.Optional;

/**
 * Service class responsible for user authentication and account management.
 * Provides functionalities such as registration, login, account deletion,
 * updating user information, and session handling.
 */
public class AuthService {
    private final JsonDAO dao;
    private User currentUser;

    /**
     * Constructs an {@code AuthService} with a specified DAO.
     *
     * @param dao the data access object used for persistence
     */
    public AuthService(JsonDAO dao) {
        this.dao = dao;
    }

    /**
     * Registers a new user if the ID and email are unique and valid.
     *
     * @param id       unique identifier of the user
     * @param name     name of the user
     * @param email    email of the user
     * @param password password of the user
     * @return {@code true} if the registration is successful; {@code false} otherwise
     */
    public boolean registerUser(String id, String name, String email, String password) {
        List<User> users = dao.loadUsers();

        if (users.stream().anyMatch(u -> u.getId().equals(id))) {
            return false;
        }

        if (users.stream().anyMatch(u -> u.getEmail().equals(email))) {
            return false;
        }

        if (!Validations.isValidEmail(email)) {
            return false;
        }

        User newUser = new User(id, name, email, password);
        users.add(newUser);
        dao.saveUsers(users);
        return true;
    }

    /**
     * Attempts to log in a user with the given credentials.
     *
     * @param id       user ID
     * @param password user password
     * @return {@code true} if login is successful; {@code false} otherwise
     */
    public boolean login(String id, String password) {
        List<User> users = dao.loadUsers();
        Optional<User> userOpt = users.stream()
                .filter(u -> u.getId().equals(id) && u.verifyPassword(password))
                .findFirst();

        if (userOpt.isPresent()) {
            currentUser = userOpt.get();
            return true;
        }
        return false;
    }

    /**
     * Deletes a user account if credentials are correct.
     *
     * @param id       user ID
     * @param password user password
     * @return {@code true} if the account was deleted; {@code false} otherwise
     */
    public boolean deleteAccount(String id, String password) {
        List<User> users = dao.loadUsers();
        Optional<User> userOpt = users.stream()
                .filter(u -> u.getId().equals(id) && u.verifyPassword(password))
                .findFirst();

        if (userOpt.isPresent()) {
            users.remove(userOpt.get());
            dao.saveUsers(users);
            currentUser = null;
            return true;
        }
        return false;
    }

    /**
     * Updates user information if the provided data is valid and not duplicated.
     *
     * @param currentId   the current user ID
     * @param newId       the new user ID
     * @param newName     the new name
     * @param newEmail    the new email
     * @param newPassword the new password
     * @return {@code true} if the update is successful; {@code false} otherwise
     */
    public boolean updateUser(String currentId, String newId, String newName, String newEmail, String newPassword) {
        List<User> users = dao.loadUsers();
        Optional<User> userOpt = users.stream()
                .filter(u -> u.getId().equals(currentId))
                .findFirst();

        if (userOpt.isPresent()) {
            User user = userOpt.get();

            // Check if new ID already exists (if different from current)
            if (!currentId.equals(newId) && users.stream().anyMatch(u -> u.getId().equals(newId))) {
                return false;
            }

            // Check if new email already exists (if different from current)
            if (!user.getEmail().equals(newEmail) && users.stream().anyMatch(u -> u.getEmail().equals(newEmail))) {
                return false;
            }

            // Validate email format
            if (!Validations.isValidEmail(newEmail)) {
                return false;
            }

            // Update user information
            user.setId(newId);
            user.setName(newName);
            user.setEmail(newEmail);
            user.setPassword(newPassword);

            // Save changes
            dao.saveUsers(users);

            // Update current user if it is the same
            if (currentUser != null && currentUser.getId().equals(currentId)) {
                currentUser = user;
            }

            return true;
        }
        return false;
    }

    /**
     * Returns the currently logged-in user.
     *
     * @return the current {@code User}, or {@code null} if no user is logged in
     */
    public User getCurrentUser() {
        return currentUser;
    }

    /**
     * Logs out the current user by clearing the session.
     */
    public void logout() {
        currentUser = null;
    }

    /**
     * Checks if a user exists by ID.
     *
     * @param id user ID
     * @return {@code true} if the user exists; {@code false} otherwise
     */
    public boolean userExists(String id) {
        List<User> users = dao.loadUsers();
        return users.stream().anyMatch(u -> u.getId().equals(id));
    }
}





