package com.cineia.service;

import com.cineia.model.User;
import com.cineia.persistence.JsonDAO;
import com.cineia.utils.Validations;

import java.util.List;
import java.util.Optional;

public class AuthService {
    private final JsonDAO dao;
    private User currentUser;

    public AuthService(JsonDAO dao) {
        this.dao = dao;
    }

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

    public boolean updateUser(String currentId, String newId, String newName, String newEmail, String newPassword) {
        List<User> users = dao.loadUsers();
        Optional<User> userOpt = users.stream()
                .filter(u -> u.getId().equals(currentId))
                .findFirst();

        if (userOpt.isPresent()) {
            User user = userOpt.get();
            
            // Verificar si el nuevo ID ya existe (si es diferente al actual)
            if (!currentId.equals(newId) && users.stream().anyMatch(u -> u.getId().equals(newId))) {
                return false;
            }
            
            // Verificar si el nuevo correo ya existe (si es diferente al actual)
            if (!user.getEmail().equals(newEmail) && users.stream().anyMatch(u -> u.getEmail().equals(newEmail))) {
                return false;
            }
            
            // Validar el formato del correo
            if (!Validations.isValidEmail(newEmail)) {
                return false;
            }
            
            // Actualizar la información
            user.setId(newId);
            user.setName(newName);
            user.setEmail(newEmail);
            user.setPassword(newPassword);
            
            // Guardar cambios
            dao.saveUsers(users);
            
            // Actualizar usuario actual si es el mismo
            if (currentUser != null && currentUser.getId().equals(currentId)) {
                currentUser = user;
            }
            
            return true;
        }
        return false;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void logout() {
        currentUser = null;
    }

    public boolean userExists(String id) {
        List<User> users = dao.loadUsers();
        return users.stream().anyMatch(u -> u.getId().equals(id));
    }
}