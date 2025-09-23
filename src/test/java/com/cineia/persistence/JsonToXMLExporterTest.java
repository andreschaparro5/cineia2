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

public class JsonToXMLExporterTest {
    
    private JsonToXMLExporter exporter;
    private Path testUsersFile;
    private Path testMoviesFile;
    private Path testRatingsFile;
    private Gson gson = new Gson();
    
    @BeforeEach
    void setUp() throws IOException {
        testUsersFile = Paths.get("src/test/java/com/cineia/persistence/data/users_xml_test.json");
        testMoviesFile = Paths.get("src/test/java/com/cineia/persistence/data/movies_xml_test.json");
        testRatingsFile = Paths.get("src/test/java/com/cineia/persistence/data/ratings_xml_test.json");
        
        Files.createDirectories(testUsersFile.getParent());
        exporter = new JsonToXMLExporter(testUsersFile, testMoviesFile, testRatingsFile);
        createTestData();
    }
    
    @AfterEach
    void tearDown() throws IOException {
        Files.deleteIfExists(testUsersFile);
        Files.deleteIfExists(testMoviesFile);
        Files.deleteIfExists(testRatingsFile);
    }
    
    private void createTestData() throws IOException {
        List<User> users = new ArrayList<>();
        users.add(new User("1", "Juan", "juan@gmail.com", "pass"));
        Files.write(testUsersFile, gson.toJson(users).getBytes());
        
        List<Movie> movies = new ArrayList<>();
        movies.add(new Movie("1", "Inception", "Sci-Fi", 2010, "Nolan", 80.0));
        Files.write(testMoviesFile, gson.toJson(movies).getBytes());
        
        List<Rating> ratings = new ArrayList<>();
        ratings.add(new Rating("1", "1", 5));
        Files.write(testRatingsFile, gson.toJson(ratings).getBytes());
    }
    
    @Test
    void jsonFilesExistTrueTest() {
        assertTrue(exporter.jsonFilesExist());
    }
    
    @Test
    void jsonFilesExistFalseTest() throws IOException {
        Files.delete(testUsersFile);
        assertFalse(exporter.jsonFilesExist());
    }
    
    @Test
    void getJsonFilesInfoTest() {
        String info = exporter.getJsonFilesInfo();
        
        assertNotNull(info);
        assertTrue(info.contains("Archivos JSON:"));
        assertTrue(info.contains("Users:"));
        assertTrue(info.contains("Movies:"));
        assertTrue(info.contains("Ratings:"));
    }
    
    @Test
    void getJsonFilesInfoContainsExistsTest() {
        String info = exporter.getJsonFilesInfo();
        assertTrue(info.contains("Existe: true"));
    }
}