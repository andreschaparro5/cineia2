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

public class JsonDAO {
    private static final Logger logger = Logger.getLogger(JsonDAO.class.getName());
    private final Gson gson = new Gson();
    private final Path usersFile;
    private final Path moviesFile;
    private final Path ratingsFile;

    public JsonDAO(Path usersFile, Path moviesFile, Path ratingsFile) {
        this.usersFile = usersFile;
        this.moviesFile = moviesFile;
        this.ratingsFile = ratingsFile;
    }

    public List<User> loadUsers() {
        try {
            if (!Files.exists(usersFile)) return new ArrayList<>();
            String json = Files.readString(usersFile);
            Type t = new TypeToken<List<User>>(){}.getType();
            List<User> list = gson.fromJson(json, t);
            return list == null ? new ArrayList<>() : list;
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Error loading users from JSON", e);
            System.out.println("No se pudo leer los usuarios");
            return new ArrayList<>();
        }
    }

    public List<Movie> loadMovies() {
        try {
            if (!Files.exists(moviesFile)) return new ArrayList<>();
            String json = Files.readString(moviesFile);
            Type t = new TypeToken<List<Movie>>(){}.getType();
            List<Movie> list = gson.fromJson(json, t);
            return list == null ? new ArrayList<>() : list;
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Error loading movies from JSON", e);
            return new ArrayList<>();
        }
    }

    public List<Rating> loadRatings() {
        try {
            if (!Files.exists(ratingsFile)) return new ArrayList<>();
            String json = Files.readString(ratingsFile);
            Type t = new TypeToken<List<Rating>>(){}.getType();
            List<Rating> list = gson.fromJson(json, t);
            return list == null ? new ArrayList<>() : list;
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Error loading ratings from JSON", e);
            return new ArrayList<>();
        }
    }

    public void saveUsers(List<User> users) {
        try {
            Files.createDirectories(usersFile.getParent());
            try (Writer w = Files.newBufferedWriter(usersFile)) {
                gson.toJson(users, w);
            }
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Error saving users to JSON", e);
            throw new RuntimeException("Failed to save users", e);
        }
    }

    public void saveMovies(List<Movie> movies) {
        try {
            Files.createDirectories(moviesFile.getParent());
            try (Writer w = Files.newBufferedWriter(moviesFile)) {
                gson.toJson(movies, w);
            }
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Error saving movies to JSON", e);
            throw new RuntimeException("Failed to save movies", e);
        }
    }

    public void saveRatings(List<Rating> ratings) {
        try {
            Files.createDirectories(ratingsFile.getParent());
            try (Writer w = Files.newBufferedWriter(ratingsFile)) {
                gson.toJson(ratings, w);
            }
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Error saving ratings to JSON", e);
            throw new RuntimeException("Failed to save ratings", e);
        }
    }
}
