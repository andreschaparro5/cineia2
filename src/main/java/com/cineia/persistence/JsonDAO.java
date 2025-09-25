package com.cineia.persistence;

import com.cineia.model.*;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.*;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Data Access Object (DAO) for handling JSON file operations for users, movies, and ratings.
 * This class provides methods to load and save data from/to JSON files using Gson library.
 */
public class JsonDAO {
    
    // Logger for tracking operations and errors
    private static final Logger logger = Logger.getLogger(JsonDAO.class.getName());
    
    // Gson instance for JSON serialization/deserialization
    private final Gson gson = new Gson();
    
    // File paths for storing users, movies, and ratings data
    private final Path usersFile;
    private final Path moviesFile;
    private final Path ratingsFile;

    /**
     * Constructs a new JsonDAO with specified file paths for data storage.
     * 
     * @param usersFile   Path to the JSON file containing user data
     * @param moviesFile  Path to the JSON file containing movie data
     * @param ratingsFile Path to the JSON file containing rating data
     */
    public JsonDAO(Path usersFile, Path moviesFile, Path ratingsFile) {
        this.usersFile = usersFile;
        this.moviesFile = moviesFile;
        this.ratingsFile = ratingsFile;
    }

    /**
     * Loads all users from the users JSON file.
     * If the file doesn't exist or an error occurs, returns an empty list.
     * 
     * @return List of User objects loaded from JSON file, or empty list if file doesn't exist or error occurs
     */
    public List<User> loadUsers() {
        try {
            // Check if the users file exists before attempting to read
            if (!Files.exists(usersFile)) {
                logger.info("Users file not found: " + usersFile + ", returning empty list");
                return new ArrayList<>();
            }
            
            // Read the entire JSON content from the file
            String json = Files.readString(usersFile);
            
            // Create TypeToken for Gson to properly deserialize List<User>
            Type userListType = new TypeToken<List<User>>(){}.getType();
            
            // Deserialize JSON string to List<User>
            List<User> userList = gson.fromJson(json, userListType);
            
            // Return the list or empty list if deserialization returned null
            return userList == null ? new ArrayList<>() : userList;
            
        } catch (IOException e) {
            // Log severe error and return empty list to prevent application crash
            logger.log(Level.SEVERE, "Error loading users from JSON file: " + usersFile, e);
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    /**
     * Loads all movies from the movies JSON file.
     * If the file doesn't exist or an error occurs, returns an empty list.
     * 
     * @return List of Movie objects loaded from JSON file, or empty list if file doesn't exist or error occurs
     */
    public List<Movie> loadMovies() {
        try {
            // Check if the movies file exists before attempting to read
            if (!Files.exists(moviesFile)) {
                logger.info("Movies file not found: " + moviesFile + ", returning empty list");
                return new ArrayList<>();
            }
            
            // Read the entire JSON content from the file
            String json = Files.readString(moviesFile);
            
            // Create TypeToken for Gson to properly deserialize List<Movie>
            Type movieListType = new TypeToken<List<Movie>>(){}.getType();
            
            // Deserialize JSON string to List<Movie>
            List<Movie> movieList = gson.fromJson(json, movieListType);
            
            // Return the list or empty list if deserialization returned null
            return movieList == null ? new ArrayList<>() : movieList;
            
        } catch (IOException e) {
            // Log severe error and return empty list to prevent application crash
            logger.log(Level.SEVERE, "Error loading movies from JSON file: " + moviesFile, e);
            return new ArrayList<>();
        }
    }

    /**
     * Loads all ratings from the ratings JSON file.
     * If the file doesn't exist or an error occurs, returns an empty list.
     * 
     * @return List of Rating objects loaded from JSON file, or empty list if file doesn't exist or error occurs
     */
    public List<Rating> loadRatings() {
        try {
            // Check if the ratings file exists before attempting to read
            if (!Files.exists(ratingsFile)) {
                logger.info("Ratings file not found: " + ratingsFile + ", returning empty list");
                return new ArrayList<>();
            }
            
            // Read the entire JSON content from the file
            String json = Files.readString(ratingsFile);
            
            // Create TypeToken for Gson to properly deserialize List<Rating>
            Type ratingListType = new TypeToken<List<Rating>>(){}.getType();
            
            // Deserialize JSON string to List<Rating>
            List<Rating> ratingList = gson.fromJson(json, ratingListType);
            
            // Return the list or empty list if deserialization returned null
            return ratingList == null ? new ArrayList<>() : ratingList;
            
        } catch (IOException e) {
            // Log severe error and return empty list to prevent application crash
            logger.log(Level.SEVERE, "Error loading ratings from JSON file: " + ratingsFile, e);
            return new ArrayList<>();
        }
    }

    /**
     * Saves a list of users to the users JSON file.
     * Creates parent directories if they don't exist.
     * 
     * @param users List of User objects to be saved to JSON file
     * @throws RuntimeException if an I/O error occurs during saving
     */
    public void saveUsers(List<User> users) {
        try {
            // Create parent directories if they don't exist
            Files.createDirectories(usersFile.getParent());
            
            // Write users list to JSON file using buffered writer for efficiency
            try (Writer writer = Files.newBufferedWriter(usersFile)) {
                gson.toJson(users, writer);
            }
            
            logger.info("Successfully saved " + users.size() + " users to: " + usersFile);
            
        } catch (IOException e) {
            // Log severe error and throw runtime exception
            logger.log(Level.SEVERE, "Error saving users to JSON file: " + usersFile, e);
            throw new RuntimeException("Failed to save users data", e);
        }
    }

    /**
     * Saves a list of movies to the movies JSON file.
     * Creates parent directories if they don't exist.
     * 
     * @param movies List of Movie objects to be saved to JSON file
     * @throws RuntimeException if an I/O error occurs during saving
     */
    public void saveMovies(List<Movie> movies) {
        try {
            // Create parent directories if they don't exist
            Files.createDirectories(moviesFile.getParent());
            
            // Write movies list to JSON file using buffered writer for efficiency
            try (Writer writer = Files.newBufferedWriter(moviesFile)) {
                gson.toJson(movies, writer);
            }
            
            logger.info("Successfully saved " + movies.size() + " movies to: " + moviesFile);
            
        } catch (IOException e) {
            // Log severe error and throw runtime exception
            logger.log(Level.SEVERE, "Error saving movies to JSON file: " + moviesFile, e);
            throw new RuntimeException("Failed to save movies data", e);
        }
    }

    /**
     * Saves a list of ratings to the ratings JSON file.
     * Creates parent directories if they don't exist.
     * 
     * @param ratings List of Rating objects to be saved to JSON file
     * @throws RuntimeException if an I/O error occurs during saving
     */
    public void saveRatings(List<Rating> ratings) {
        try {
            // Create parent directories if they don't exist
            Files.createDirectories(ratingsFile.getParent());
            
            // Write ratings list to JSON file using buffered writer for efficiency
            try (Writer writer = Files.newBufferedWriter(ratingsFile)) {
                gson.toJson(ratings, writer);
            }
            
            logger.info("Successfully saved " + ratings.size() + " ratings to: " + ratingsFile);
            
        } catch (IOException e) {
            // Log severe error and throw runtime exception
            logger.log(Level.SEVERE, "Error saving ratings to JSON file: " + ratingsFile, e);
            throw new RuntimeException("Failed to save ratings data", e);
        }
    }
}