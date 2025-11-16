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

public class JsonToXMLExporter {
    private static final Logger logger = Logger.getLogger(JsonToXMLExporter.class.getName());
    private final Gson gson = new Gson();
    private final Path usersFile;
    private final Path moviesFile;
    private final Path ratingsFile;

    // Constructor que usa las rutas automáticas
    public JsonToXMLExporter() {
        this.usersFile = Paths.get("src/main/resources/com/cineia/data/json/users.json");
        this.moviesFile = Paths.get("src/main/resources/com/cineia/data/json/movies.json");
        this.ratingsFile = Paths.get("src/main/resources/com/cineia/data/json/rating.json");
    }

    // Constructor alternativo por si se necesitan rutas personalizadas
    public JsonToXMLExporter(Path usersFile, Path moviesFile, Path ratingsFile) {
        this.usersFile = usersFile;
        this.moviesFile = moviesFile;
        this.ratingsFile = ratingsFile;
    }

    /**
     * Exporta todos los datos (usuarios, películas y calificaciones) a archivos XML en el directorio por defecto
     */
    public boolean exportAllToXML() {
        return exportAllToXML(Paths.get("src/main/resources/com/cineia/data/xml/"));
    }

    /**
     * Exporta todos los datos (usuarios, películas y calificaciones) a archivos XML
     * @param outputDir Directorio donde se guardarán los archivos XML
     */
    public boolean exportAllToXML(Path outputDir) {
        try {
            Files.createDirectories(outputDir);
            exportUsersToXML(outputDir.resolve("users.xml"));
            exportMoviesToXML(outputDir.resolve("movies.xml"));
            exportRatingsToXML(outputDir.resolve("ratings.xml"));
            logger.info("Exportación completa a XML exitosa en: " + outputDir);
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Error exportando datos a XML", e);
            return false;
        }
        return true;
    }

    /**
     * Exporta usuarios a archivo XML en ubicación por defecto
     */
    public void exportUsersToXML() {
        exportUsersToXML(Paths.get("src/main/resources/com/cineia/data/xml/users.xml"));
    }

    /**
     * Exporta usuarios a archivo XML
     * @param outputFile Archivo de salida para usuarios
     */
    public void exportUsersToXML(Path outputFile) {
        try {
            List<User> users = loadUsers();
            Files.createDirectories(outputFile.getParent());
            
            try (PrintWriter writer = new PrintWriter(new FileWriter(outputFile.toFile()))) {
                writer.println("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
                writer.println("<users>");
                
                for (User user : users) {
                    writer.println("  <user>");
                    writer.printf("    <id>%s</id>%n", escapeXML(user.getId()));
                    writer.printf("    <name>%s</name>%n", escapeXML(user.getName()));
                    writer.printf("    <email>%s</email>%n", escapeXML(user.getEmail()));
                    writer.printf("    <password>%s</password>%n", escapeXML(user.getPassword()));
                    writer.println("  </user>");
                }
                
                writer.println("</users>");
            }
            logger.info("Usuarios exportados a XML: " + outputFile);
            logger.info("Total de usuarios exportados: " + users.size());
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Error exportando usuarios a XML", e);
            throw new RuntimeException("Error exportando usuarios a XML", e);
        }
    }

    /**
     * Exporta películas a archivo XML en ubicación por defecto
     */
    public void exportMoviesToXML() {
        exportMoviesToXML(Paths.get("src/main/resources/com/cineia/data/xml/movies.xml"));
    }

    /**
     * Exporta películas a archivo XML
     * @param outputFile Archivo de salida para películas
     */
    public void exportMoviesToXML(Path outputFile) {
        try {
            List<Movie> movies = loadMovies();
            Files.createDirectories(outputFile.getParent());
            
            try (PrintWriter writer = new PrintWriter(new FileWriter(outputFile.toFile()))) {
                writer.println("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
                writer.println("<movies>");
                
                for (Movie movie : movies) {
                    writer.println("  <movie>");
                    writer.printf("    <id>%s</id>%n", escapeXML(movie.getId()));
                    writer.printf("    <title>%s</title>%n", escapeXML(movie.getTitle()));
                    writer.printf("    <genre>%s</genre>%n", escapeXML(movie.getGenre()));
                    writer.printf("    <year>%d</year>%n", movie.getYear());
                    writer.printf("    <director>%s</director>%n", escapeXML(movie.getDirector()));
                    writer.printf("    <duration>%.2f</duration>%n", movie.getDuration());
                    writer.println("  </movie>");
                }
                
                writer.println("</movies>");
            }
            logger.info("Películas exportadas a XML: " + outputFile);
            logger.info("Total de películas exportadas: " + movies.size());
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Error exportando películas a XML", e);
            throw new RuntimeException("Error exportando películas a XML", e);
        }
    }

    /**
     * Exporta calificaciones a archivo XML en ubicación por defecto
     */
    public void exportRatingsToXML() {
        exportRatingsToXML(Paths.get("src/main/resources/com/cineia/data/xml/ratings.xml"));
    }

    /**
     * Exporta calificaciones a archivo XML
     * @param outputFile Archivo de salida para calificaciones
     */
    public void exportRatingsToXML(Path outputFile) {
        try {
            List<Rating> ratings = loadRatings();
            Files.createDirectories(outputFile.getParent());
            
            try (PrintWriter writer = new PrintWriter(new FileWriter(outputFile.toFile()))) {
                writer.println("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
                writer.println("<ratings>");
                
                for (Rating rating : ratings) {
                    writer.println("  <rating>");
                    writer.printf("    <user_id>%s</user_id>%n", escapeXML(rating.getUserId()));
                    writer.printf("    <movie_id>%s</movie_id>%n", escapeXML(rating.getMovieId()));
                    writer.printf("    <stars>%d</stars>%n", rating.getStars());
                    writer.println("  </rating>");
                }
                
                writer.println("</ratings>");
            }
            logger.info("Calificaciones exportadas a XML: " + outputFile);
            logger.info("Total de calificaciones exportadas: " + ratings.size());
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Error exportando calificaciones a XML", e);
            throw new RuntimeException("Error exportando calificaciones a XML", e);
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
            logger.log(Level.SEVERE, "Error loading users for XML export", e);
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
            logger.log(Level.SEVERE, "Error loading movies for XML export", e);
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
            logger.log(Level.SEVERE, "Error loading ratings for XML export", e);
            return new ArrayList<>();
        }
    }

    /**
     * Escapa caracteres especiales para XML
     */
    private String escapeXML(String value) {
        if (value == null) return "";
        return value.replace("&", "&amp;")
                   .replace("<", "&lt;")
                   .replace(">", "&gt;")
                   .replace("\"", "&quot;")
                   .replace("'", "&apos;");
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
