package com.cineia.service;

import com.cineia.persistence.JsonDAO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.nio.file.Path;

public class AuthServiceTest {
    JsonDAO jsonDAO = new JsonDAO(
        Path.of("src/test/java/com/cineia/service/data/users.json"), 
        Path.of("src/test/java/com/cineia/service/data/movies.json"), 
        Path.of("src/test/java/com/cineia/service/data/rating.json")
    );
    AuthService authService = new AuthService(jsonDAO);
    
    @BeforeEach
    void setup() {
        JsonDAO jsonDAO = new JsonDAO(
            Path.of("src/test/java/com/cineia/service/data/users.json"), 
            Path.of("src/test/java/com/cineia/service/data/movies.json"), 
            Path.of("src/test/java/com/cineia/service/data/rating.json")
        );
        AuthService authService = new AuthService(jsonDAO);
        try {
            FileWriter w = new FileWriter(new File("src/test/java/com/cineia/service/data/users.json"));
            w.write("");
            w.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    @Test
    void registerUserTest() {
        assertTrue(authService.registerUser("10", "Arturo", "arturo@gmail", "1234"));
    }
    
    @Test
    void registerUserDuplicateIdTest() {
        // Asumiendo que ya existe un usuario con ID "1"
        authService.registerUser("1", "Nuevo Usuario", "nuevo@gmail.com", "password");
        assertFalse(authService.registerUser("1", "Nuevo Usuario", "nuevo@gmail.com", "password"));
    }
    
    @Test
    void registerUserDuplicateEmailTest() {
        // Asumiendo que ya existe un usuario con este email
        authService.registerUser("999", "Nuevo Usuario", "admin@gmail.com", "password");
        assertFalse(authService.registerUser("999", "Nuevo Usuario", "admin@gmail.com", "password"));
    }
}