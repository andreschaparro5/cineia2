package com.cineia.persistence;

import com.cineia.model.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class JsonDAOTest {
    
    private JsonDAO jsonDAO;
    private Path usersTestFile;
    private Path moviesTestFile;
    private Path ratingsTestFile;
    
    @BeforeEach
    void setUp() {
        // Crear rutas de archivos de prueba
        usersTestFile = Path.of("cineia/src/test/java/com/cineia/service/data/users_test.json");
        moviesTestFile = Path.of("cineia/src/test/java/com/cineia/service/data/movies_test.json");
        ratingsTestFile = Path.of("cineia/src/test/java/com/cineia/service/data/ratings_test.json");
        
        jsonDAO = new JsonDAO(usersTestFile, moviesTestFile, ratingsTestFile);
        
        // Limpiar archivos de prueba si existen
        cleanupTestFiles();
    }
    
    @AfterEach
    void cleanup() {
        // Limpiar archivos de prueba después de cada test
        cleanupTestFiles();
    }
    
    private void cleanupTestFiles() {
        try {
            Files.deleteIfExists(usersTestFile);
            Files.deleteIfExists(moviesTestFile);
            Files.deleteIfExists(ratingsTestFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    @Test
    void loadUsersFileNotExistsTest() {
        List<User> users = jsonDAO.loadUsers();
        
        assertNotNull(users);
        assertTrue(users.isEmpty());
    }
    
    @Test
    void loadUsersEmptyFileTest() throws IOException {
        // Crear archivo vacío
        Files.createDirectories(usersTestFile.getParent());
        Files.write(usersTestFile, "".getBytes());
        
        List<User> users = jsonDAO.loadUsers();
        
        assertNotNull(users);
        assertTrue(users.isEmpty());
    }

}