package com.cineia.controller;

import com.cineia.service.AuthService;

public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }
    
    public AuthService getAuthService(){
        return authService;
    }
    
    /**
     * Metodo para iniciar sesión
     * */
    public String login(String[] credentials) {
        return authService.login(credentials[0], credentials[1]) ? authService.getCurrentUser().toString() : null;
    }
    
    /**
     * Metodo para registrar el usuario
     * */
    public boolean registerUser(String[] data) {
        return authService.registerUser(data[0], data[1], data[2], data[3]);
    }
    
    /**
     * Metodo para eliminar la cuenta
     * */
    public boolean deleteAccount(String[] credentials) {
        return authService.deleteAccount(credentials[0], credentials[1]);
    }
    
    /**
     * Actualizar información
     * */
    public boolean updateUserInformation(String currentId, String newId, String newName, String newEmail, String newPassword) {
        return authService.updateUser(currentId, newId, newName, newEmail, newPassword);
    }
    
    // currentId, newId, newName, newEmail, newPassword
    public String[] getUpdateData(String[] data) {
        return data;
    }
}
