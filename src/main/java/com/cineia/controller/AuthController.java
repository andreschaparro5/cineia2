package com.cineia.controller;

import com.cineia.service.AuthService;

/**
 * Controller responsible for managing authentication and user-related operations.
 * <p>
 * This class serves as an intermediary between the {@link AuthService} and
 * other layers of the application, such as the user interface. It delegates
 * the core authentication and account management logic to the service layer.
 * </p>
 */
public class AuthController {
    private final AuthService authService;

    /**
     * Constructs an {@code AuthController} with the given authentication service.
     *
     * @param authService the authentication service to be used by this controller
     */
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    /**
     * Returns the authentication service associated with this controller.
     *
     * @return the {@link AuthService} instance
     */
    public AuthService getAuthService() {
        return authService;
    }

    /**
     * Attempts to log in a user with the provided credentials.
     *
     * @param credentials an array of strings containing:
     *                    index 0: user ID or username,
     *                    index 1: password
     * @return a string representation of the authenticated user if the login is successful;
     *         {@code null} otherwise
     */
    public String login(String[] credentials) {
        return authService.login(credentials[0], credentials[1]) ? authService.getCurrentUser().toString() : null;
    }

    /**
     * Registers a new user with the provided data.
     *
     * @param data an array of strings containing:
     *             index 0: user ID,
     *             index 1: name,
     *             index 2: email,
     *             index 3: password
     * @return {@code true} if the registration was successful; {@code false} otherwise
     */
    public boolean registerUser(String[] data) {
        return authService.registerUser(data[0], data[1], data[2], data[3]);
    }

    /**
     * Deletes a user account using the provided credentials.
     *
     * @param credentials an array of strings containing:
     *                    index 0: user ID or username,
     *                    index 1: password
     * @return {@code true} if the account was successfully deleted; {@code false} otherwise
     */
    public boolean deleteAccount(String[] credentials) {
        return authService.deleteAccount(credentials[0], credentials[1]);
    }

    /**
     * Updates the information of an existing user.
     *
     * @param currentId   the current user ID
     * @param newId       the new user ID
     * @param newName     the new name
     * @param newEmail    the new email
     * @param newPassword the new password
     * @return {@code true} if the update was successful; {@code false} otherwise
     */
    public boolean updateUserInformation(String currentId, String newId, String newName, String newEmail, String newPassword) {
        return authService.updateUser(currentId, newId, newName, newEmail, newPassword);
    }

    /**
     * Returns the update data as it was received.
     *
     * @param data an array of strings containing:
     *             index 0: current user ID,
     *             index 1: new user ID,
     *             index 2: new name,
     *             index 3: new email,
     *             index 4: new password
     * @return the same {@code data} array passed as input
     */
    public String[] getUpdateData(String[] data) {
        return data;
    }
}
