package com.cineia.persistence;

import com.cineia.model.Movie;
import com.cineia.model.Rating;
import com.cineia.model.User;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class JsonToCSVExporter {
    private static final Logger logger = Logger.getLogger(JsonToCSVExporter.class.getName());
    private final Gson gson = new Gson();
    private final Path usersFile;
    private final Path moviesFile;
    private final Path ratingsFile;

    // Constructor que usa las rutas automáticas
    public JsonToCSVExporter() {
        this.usersFile = Paths.get("src/main/resources/com/cineia/data/json/users.json");
        this.moviesFile = Paths.get("src/main/resources/com/cineia/data/json/movies.json");
        this.ratingsFile = Paths.get("src/main/resources/com/cineia/data/json/rating.json");
    }

    // Constructor alternativo por si se necesitan rutas personalizadas
    public JsonToCSVExporter(Path usersFile, Path moviesFile, Path ratingsFile) {
        this.usersFile = usersFile;
        this.moviesFile = moviesFile;
        this.ratingsFile = ratingsFile;
    }

    /**
     * Exporta todos los datos (usuarios, películas y calificaciones) a archivos CSV en el directorio por defecto
     */
    public boolean exportAllToCSV() {
        return exportAllToCSV(Paths.get("src/main/resources/com/cineia/data/csv/"));
    }

    /**
     * Exporta todos los datos (usuarios, películas y calificaciones) a archivos CSV
     * @param outputDir Directorio donde se guardarán los archivos CSV
     */
    public boolean exportAllToCSV(Path outputDir) {
        try {
            Files.createDirectories(outputDir);
            exportUsersToCSV(outputDir.resolve("users.csv"));
            exportMoviesToCSV(outputDir.resolve("movies.csv"));
            exportRatingsToCSV(outputDir.resolve("ratings.csv"));
            logger.info("Exportación completa a CSV exitosa en: " + outputDir);
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Error exportando datos a CSV", e);
			return false;
        }
        
        return true;
    }

    /**
     * Exporta usuarios a archivo CSV en ubicación por defecto
     */
    public void exportUsersToCSV() {
        exportUsersToCSV(Paths.get("src/main/resources/com/cineia/data/csv/users.csv"));
    }

    /**
     * Exporta usuarios a archivo CSV
     * @param outputFile Archivo de salida para usuarios
     */
    public void exportUsersToCSV(Path outputFile) {
        try {
            List<User> users = loadUsers();
            Files.createDirectories(outputFile.getParent());
            
            try (PrintWriter writer = new PrintWriter(new FileWriter(outputFile.toFile()))) {
                // Escribir encabezados
                writer.println("id,name,email,password");
                
                // Escribir datos
                for (User user : users) {
                    writer.printf("%s,%s,%s,%s%n",
                            escapeCSV(user.getId()),
                            escapeCSV(user.getName()),
                            escapeCSV(user.getEmail()),
                            escapeCSV(user.getPassword()));
                }
            }
            logger.info("Usuarios exportados a CSV: " + outputFile);
            logger.info("Total de usuarios exportados: " + users.size());
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Error exportando usuarios a CSV", e);
            throw new RuntimeException("Error exportando usuarios a CSV", e);
        }
    }

    /**
     * Exporta películas a archivo CSV en ubicación por defecto
     */
    public void exportMoviesToCSV() {
        exportMoviesToCSV(Paths.get("src/main/resources/com/cineia/data/csv/movies.csv"));
    }

    /**
     * Exporta películas a archivo CSV
     * @param outputFile Archivo de salida para películas
     */
    public void exportMoviesToCSV(Path outputFile) {
        try {
            List<Movie> movies = loadMovies();
            Files.createDirectories(outputFile.getParent());
            
            try (PrintWriter writer = new PrintWriter(new FileWriter(outputFile.toFile()))) {
                // Escribir encabezados
                writer.println("id,title,genre,year,director,duration");
                
                // Escribir datos
                for (Movie movie : movies) {
                    writer.printf("%s,%s,%s,%d,%s,%.2f%n",
                            escapeCSV(movie.getId()),
                            escapeCSV(movie.getTitle()),
                            escapeCSV(movie.getGenre()),
                            movie.getYear(),
                            escapeCSV(movie.getDirector()),
                            movie.getDuration());
                }
            }
            logger.info("Películas exportadas a CSV: " + outputFile);
            logger.info("Total de películas exportadas: " + movies.size());
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Error exportando películas a CSV", e);
            throw new RuntimeException("Error exportando películas a CSV", e);
        }
    }

    /**
     * Exporta calificaciones a archivo CSV en ubicación por defecto
     */
    public void exportRatingsToCSV() {
        exportRatingsToCSV(Paths.get("src/main/resources/com/cineia/data/csv/ratings.csv"));
    }

    /**
     * Exporta calificaciones a archivo CSV
     * @param outputFile Archivo de salida para calificaciones
     */
    public void exportRatingsToCSV(Path outputFile) {
        try {
            List<Rating> ratings = loadRatings();
            Files.createDirectories(outputFile.getParent());
            
            try (PrintWriter writer = new PrintWriter(new FileWriter(outputFile.toFile()))) {
                // Escribir encabezados
                writer.println("user_id,movie_id,stars");
                
                // Escribir datos
                for (Rating rating : ratings) {
                    writer.printf("%s,%s,%d%n",
                            escapeCSV(rating.getUserId()),
                            escapeCSV(rating.getMovieId()),
                            rating.getStars());
                }
            }
            logger.info("Calificaciones exportadas a CSV: " + outputFile);
            logger.info("Total de calificaciones exportadas: " + ratings.size());
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Error exportando calificaciones a CSV", e);
            throw new RuntimeException("Error exportando calificaciones a CSV", e);
        }
    }

    // Métodos para cargar datos desde JSON
    private List<User> loadUsers() {
        try {
            if (!Files.exists(usersFile)) {
                logger.warning("Archivo de usuarios no encontrado: " + usersFile);
                return new ArrayList<>();
            }
            String json = Files.readString(usersFile);
            Type type = new TypeToken<List<User>>(){}.getType();
            List<User> list = gson.fromJson(json, type);
            return list == null ? new ArrayList<>() : list;
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Error loading users for CSV export", e);
            return new ArrayList<>();
        }
    }

    private List<Movie> loadMovies() {
        try {
            if (!Files.exists(moviesFile)) {
                logger.warning("Archivo de películas no encontrado: " + moviesFile);
                return new ArrayList<>();
            }
            String json = Files.readString(moviesFile);
            Type type = new TypeToken<List<Movie>>(){}.getType();
            List<Movie> list = gson.fromJson(json, type);
            return list == null ? new ArrayList<>() : list;
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Error loading movies for CSV export", e);
            return new ArrayList<>();
        }
    }

    private List<Rating> loadRatings() {
        try {
            if (!Files.exists(ratingsFile)) {
                logger.warning("Archivo de calificaciones no encontrado: " + ratingsFile);
                return new ArrayList<>();
            }
            String json = Files.readString(ratingsFile);
            Type type = new TypeToken<List<Rating>>(){}.getType();
            List<Rating> list = gson.fromJson(json, type);
            return list == null ? new ArrayList<>() : list;
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Error loading ratings for CSV export", e);
            return new ArrayList<>();
        }
    }

    /**
     * Escapa caracteres especiales para CSV
     */
    private String escapeCSV(String value) {
        if (value == null) return "";
        // Si contiene comas, comillas o saltos de línea, encerrar entre comillas
        if (value.contains(",") || value.contains("\"") || value.contains("\n")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }

    /**
     * Verifica si los archivos JSON existen
     */
    public boolean jsonFilesExist() {
        return Files.exists(usersFile) && Files.exists(moviesFile) && Files.exists(ratingsFile);
    }

    /**
     * Obtiene información sobre los archivos JSON
     */
    public String getJsonFilesInfo() {
        StringBuilder info = new StringBuilder();
        info.append("Archivos JSON:\n");
        info.append("- Users: ").append(usersFile).append(" - Existe: ").append(Files.exists(usersFile)).append("\n");
        info.append("- Movies: ").append(moviesFile).append(" - Existe: ").append(Files.exists(moviesFile)).append("\n");
        info.append("- Ratings: ").append(ratingsFile).append(" - Existe: ").append(Files.exists(ratingsFile));
        return info.toString();
    }
}
