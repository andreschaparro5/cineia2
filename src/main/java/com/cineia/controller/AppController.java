package com.cineia.controller;

import com.cineia.Main;
import com.cineia.model.*;
import com.cineia.persistence.JsonDAO;
import com.cineia.service.MovieService;
import com.cineia.service.RecommendationService;
import com.cineia.utils.Validations;

import java.util.*;
import java.util.stream.Collectors;

public class AppController {
    private final JsonDAO dao;
    private final MovieService movieService;
    private final RecommendationService recommendationService;
    private AuthController authController;
    private List<User> users;
    private List<Movie> movies;
    private List<Rating> ratings;

    public AppController(JsonDAO dao) {
        this.dao = dao;
        this.movieService = new MovieService();
        this.recommendationService = new RecommendationService();
        this.authController = Main.authCtrl;
        loadData();
    }

    public void setAuthController(AuthController authController) {
        this.authController = authController;
    }
    
    public AuthController getAuthController(){
        return authController;
    }

    public JsonDAO getDao() {
        return dao;
    }

    private void loadData() {
        this.users = dao.loadUsers();
        this.movies = dao.loadMovies();
        this.ratings = dao.loadRatings();
    }

    public void addMovie(String id, String title, String genre, int year, String director, double duration) {
        if (movies.stream().anyMatch(m -> m.getId().equals(id))) {
            return;
        }
        
        if (!Validations.isValidDuration(String.valueOf(duration))) {
            return;
        }
        
        Movie movie = new Movie(id, title, genre, year, director, duration);
        movies.add(movie);
        dao.saveMovies(movies);
    }
    
    public String getMovies(){
        String moviesText = "";
        
        for(Movie movie : movies){
            moviesText += movie.toString();
        }
        
        return moviesText;
    }
    
    public void rateMovie(User user, String movieId, int stars) {
        Optional<Movie> movieOpt = movies.stream()
                .filter(m -> m.getId().equals(movieId))
                .findFirst();
        
        if (movieOpt.isEmpty()) {
            return;
        }
        
        if (!Validations.isValidStars(stars)) {
            return;
        }
        
        Optional<Rating> existingRating = ratings.stream()
                .filter(r -> r.getUserId().equals(user.getId()) && 
                            r.getMovieId().equals(movieId))
                .findFirst();
        
        if (existingRating.isPresent()) {
            existingRating.get().setStars(stars);
        } else {
            Rating newRating = new Rating(user.getId(), movieId, stars);
            ratings.add(newRating);
        }
        
        dao.saveRatings(ratings);
    }

    public String getReports() {
        StringBuilder report = new StringBuilder();
        Map<String, Double> averageRatings = movieService.calculateAverageRatings(ratings);
        Map<String, String> movieTitles = movies.stream()
                .collect(Collectors.toMap(Movie::getId, Movie::getTitle));
        
        // Top 10 películas mejor calificadas
        report.append("=== TOP 10 PELÍCULAS MEJOR CALIFICADAS ===\n");
        List<Map.Entry<String, Double>> topMovies = averageRatings.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(10)
                .collect(Collectors.toList());
        
        if (topMovies.isEmpty()) {
            report.append("No hay películas calificadas para mostrar.\n");
        } else {
            for (Map.Entry<String, Double> entry : topMovies) {
                String movieId = entry.getKey();
                double rating = entry.getValue();
                String title = movieTitles.getOrDefault(movieId, "Película desconocida");
                report.append(String.format("%s - Calificación: %.2f★%n", title, rating));
            }
        }
        
        // Usuarios más activos
        report.append("\n=== USUARIOS MÁS ACTIVOS (Top 5) ===\n");
        List<String> activeUsers = movieService.getMostActiveUsers(ratings, 5);
        if (activeUsers.isEmpty()) {
            report.append("No hay usuarios activos para mostrar.\n");
        } else {
            for (String userId : activeUsers) {
                Optional<User> user = users.stream()
                        .filter(u -> u.getId().equals(userId))
                        .findFirst();
                if (user.isPresent()) {
                    long ratingCount = ratings.stream()
                            .filter(r -> r.getUserId().equals(userId))
                            .count();
                    report.append(String.format("%s (%s) - %d calificaciones%n", 
                        user.get().getName(), user.get().getId(), ratingCount));
                }
            }
        }
        
        // Estadísticas generales
        report.append("\n=== ESTADÍSTICAS GENERALES ===\n");
        report.append(String.format("Total de películas: %d%n", movies.size()));
        report.append(String.format("Total de usuarios: %d%n", users.size()));
        report.append(String.format("Total de calificaciones: %d%n", ratings.size()));
        
        if (!ratings.isEmpty()) {
            double averageAllRatings = ratings.stream()
                    .mapToInt(Rating::getStars)
                    .average()
                    .orElse(0.0);
            report.append(String.format("Calificación promedio general: %.2f★%n", averageAllRatings));
            
            // Película con más calificaciones
            Map<String, Long> ratingCounts = ratings.stream()
                    .collect(Collectors.groupingBy(Rating::getMovieId, Collectors.counting()));
            
            Optional<Map.Entry<String, Long>> mostRated = ratingCounts.entrySet().stream()
                    .max(Map.Entry.comparingByValue());
            
            if (mostRated.isPresent()) {
                String movieId = mostRated.get().getKey();
                long count = mostRated.get().getValue();
                String title = movieTitles.getOrDefault(movieId, "Película desconocida");
                report.append(String.format("Película más calificada: %s (%d calificaciones)%n", title, count));
            }
        } else {
            report.append("No hay calificaciones para mostrar estadísticas.\n");
        }
        
        return report.toString();
    }

    public String showRecommendations(User user) {
        loadData();
        Map<String, Double> recommendations = recommendationService.getRecommendations(
            user.getId(), ratings, 10);
        
        Map<String, Double> averageRatings = movieService.calculateAverageRatings(ratings);
        
        // Recomendaciones personalizadas
        if (recommendations.isEmpty()) {
            return "No hay recomendaciones disponibles para ti todavía. \n ¡Califica más películas para obtener recomendaciones mejores!";
        }
        
        StringBuilder data = new StringBuilder();
        data.append("=== TUS RECOMENDACIONES PERSONALIZADAS ===\n\n");
        
        recommendations.forEach((movieId, predictedRating) -> {
            Optional<Movie> movieOpt = movies.stream()
                    .filter(m -> m.getId().equals(movieId))
                    .findFirst();
            
            if (movieOpt.isPresent()) {
                Movie movie = movieOpt.get();
                double avgRating = averageRatings.getOrDefault(movieId, 0.0);
                data.append(String.format("%s (%.2f horas) - %s - %s%n", 
                        movie.getTitle(), 
                        movie.getDuration(), 
                        movie.getGenre(), 
                        movie.getDirector()));
                data.append(String.format("   Predicción: %.2f | Rating promedio: %.2f%n%n", 
                        predictedRating, 
                        avgRating));
            }
        });
        return data.toString();
    }

    public String editProfile(User user, String[] data) {
        String currentId = data[0];
        String newId = data[1];
        String newName = data[2];
        String newEmail = data[3];
        String newPassword = data[4];
        
        // Verificar que el ID actual coincida
        if (!currentId.equals(user.getId())) {
            return "El ID actual no coincide";
        }
        
        // Mantener valores actuales si los campos están vacíos
        if (newId.isEmpty()) newId = user.getId();
        if (newName.isEmpty()) newName = user.getName();
        if (newEmail.isEmpty()) newEmail = user.getEmail();
        if (newPassword.isEmpty()) newPassword = user.getPassword();
        
        if (authController.updateUserInformation(currentId, newId, newName, newEmail, newPassword)) {
            
            // Si el ID cambió, actualizar las calificaciones
            if (!currentId.equals(newId)) {
                for (Rating rating : ratings) {
                    if (rating.getUserId().equals(currentId)) {
                        rating.setUserId(newId);
                    }
                }
                dao.saveRatings(ratings);
            }
            
            // Recargar datos
            loadData();
            
            return "Información actualizada correctamente";
        } else {
            return "Error al actualizar la información. Verifique que el nuevo ID o correo no estén en uso.";
        }
    }

    public String editMovie(
            String id, 
            String title, 
            String genre, 
            String yearStr, 
            String director,
            String durationStr
        ) {
        Optional<Movie> movieOpt = movies.stream().filter(m -> m.getId().equals(id)).findFirst();
        
        if (movieOpt.isEmpty()) {
            return "Película no encontrada";
        }
        
        Movie movie = movieOpt.get();
        
        if (!title.isEmpty()) movie.setTitle(title);
        
        if (!genre.isEmpty()) movie.setGenre(genre);
        
        if (!yearStr.isEmpty()) {
            try {
                int year = Integer.parseInt(yearStr);
                movie.setYear(year);
            } catch (NumberFormatException e) {
                return "Formato de año invalido";
            }
        }
        
        if (!director.isEmpty()) movie.setDirector(director);
        
        if (!durationStr.isEmpty()) {
            try {
                double duration = Double.parseDouble(durationStr);
                movie.setDuration(duration);
            } catch (NumberFormatException e) {
                return "Formato de duración inválido";
            }
        }
        
        dao.saveMovies(movies);
        return "Película actualizada correctamente";
    }

    public boolean deleteMovie(String id) {
        boolean removed = movies.removeIf(m -> m.getId().equals(id));
        
        if (removed) {
            ratings.removeIf(r -> r.getMovieId().equals(id));
            dao.saveMovies(movies);
            dao.saveRatings(ratings);
            return true;
        } else {
            return false;
        }
    }
    
    // Métodos adicionales para obtener datos específicos
    public List<Movie> getAllMovies() {
        return new ArrayList<>(movies);
    }
    
    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }
    
    public List<Rating> getAllRatings() {
        return new ArrayList<>(ratings);
    }
    
    public Optional<Movie> getMovieById(String movieId) {
        return movies.stream()
                .filter(m -> m.getId().equals(movieId))
                .findFirst();
    }
    
    public Optional<User> getUserById(String userId) {
        return users.stream()
                .filter(u -> u.getId().equals(userId))
                .findFirst();
    }
}

















