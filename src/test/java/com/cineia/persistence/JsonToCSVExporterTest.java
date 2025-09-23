package com.cineia.persistence;

import com.cineia.model.Movie;
import com.cineia.model.Rating;
import com.cineia.model.User;
import com.google.gson.Gson;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class JsonToCSVExporterTest {
    
    private JsonToCSVExporter exporter;
    private Path testUsersFile;
    private Path testMoviesFile;
    private Path testRatingsFile;
    private Path testOutputDir;
    private Gson gson = new Gson();
    
    @BeforeEach
    void setUp() throws IOException {
        // Crear archivos JSON de prueba
        testUsersFile = Paths.get("src/test/java/com/cineia/persistence/data/users_test.json");
        testMoviesFile = Paths.get("src/test/java/com/cineia/persistence/data/movies_test.json");
        testRatingsFile = Paths.get("src/test/java/com/cineia/persistence/data/ratings_test.json");
        testOutputDir = Paths.get("src/test/java/com/cineia/persistence/export");
        
        // Crear directorios
        Files.createDirectories(testUsersFile.getParent());
        Files.createDirectories(testOutputDir);
        
        // Crear exporter con rutas de prueba
        exporter = new JsonToCSVExporter(testUsersFile, testMoviesFile, testRatingsFile);
        
        // Crear datos de prueba
        createTestData();
    }
    
    private void createTestData() throws IOException {
        // Crear usuarios de prueba
        List<User> testUsers = new ArrayList<>();
        testUsers.add(new User("1", "Juan Pérez", "juan@gmail.com", "password123"));
        testUsers.add(new User("2", "María García", "maria@gmail.com", "password456"));
        Files.write(testUsersFile, gson.toJson(testUsers).getBytes());
        
        // Crear películas de prueba
        List<Movie> testMovies = new ArrayList<>();
        testMovies.add(new Movie("1", "Inception", "Sci-Fi", 2010, "Christopher Nolan", 80.0));
        testMovies.add(new Movie("2", "The Matrix", "Action", 1999, "Wachowski Sisters", 80.0));
        Files.write(testMoviesFile, gson.toJson(testMovies).getBytes());
        
        // Crear calificaciones de prueba
        List<Rating> testRatings = new ArrayList<>();
        testRatings.add(new Rating("1", "1", 5));
        testRatings.add(new Rating("1", "2", 4));
        Files.write(testRatingsFile, gson.toJson(testRatings).getBytes());
    }
    
    @Test
    void constructorDefaultTest() {
        JsonToCSVExporter defaultExporter = new JsonToCSVExporter();
        assertNotNull(defaultExporter);
    }
    
    @Test
    void exportAllToCSVDefaultTest() {
        assertDoesNotThrow(() -> exporter.exportAllToCSV());
    }
    
    @Test
    void exportAllToCSVWithPathTest() {
        Path customOutputDir = testOutputDir.resolve("custom");
        
        assertDoesNotThrow(() -> exporter.exportAllToCSV(customOutputDir));
        
        // Verificar que los archivos fueron creados
        assertTrue(Files.exists(customOutputDir.resolve("users.csv")));
        assertTrue(Files.exists(customOutputDir.resolve("movies.csv")));
        assertTrue(Files.exists(customOutputDir.resolve("ratings.csv")));
    }
    
    @Test
    void exportAllToCSVCreatesDirectoryTest() throws IOException {
        Path nonExistentDir = testOutputDir.resolve("new_directory");
        
        // Verificar que el directorio no existe
        assertFalse(Files.exists(nonExistentDir));
        
        assertDoesNotThrow(() -> exporter.exportAllToCSV(nonExistentDir));
        
        // Verificar que el directorio fue creado
        assertTrue(Files.exists(nonExistentDir));
        
        // Cleanup
        Files.deleteIfExists(nonExistentDir.resolve("users.csv"));
        Files.deleteIfExists(nonExistentDir.resolve("movies.csv"));
        Files.deleteIfExists(nonExistentDir.resolve("ratings.csv"));
        Files.deleteIfExists(nonExistentDir);
    }   
}