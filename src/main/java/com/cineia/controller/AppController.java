package com.cineia.controller;

import com.cineia.Main;
import com.cineia.model.*;
import com.cineia.persistence.JsonDAO;
import com.cineia.persistence.JsonToCSVExporter;
import com.cineia.persistence.JsonToXMLExporter;
import com.cineia.service.MovieService;
import com.cineia.service.RecommendationService;
import com.cineia.utils.Validations;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Controller class responsible for managing the core application logic,
 * including movies, users, ratings, and recommendations.
 * <p>
 * This class interacts with the persistence layer through {@link JsonDAO},
 * provides services such as adding movies, rating movies, generating reports,
 * handling recommendations, and editing user and movie profiles.
 * </p>
 */
public class AppController {
    private final JsonDAO dao;
    private final JsonToCSVExporter csvExporter;
    private final JsonToXMLExporter xmlExporter;
    private final MovieService movieService;
    private final RecommendationService recommendationService;
    private AuthController authController;
    private List<User> users;
    private List<Movie> movies;
    private List<Rating> ratings;

    /**
     * Constructs an {@code AppController} with the given DAO.
     *
     * @param dao the data access object used for loading and saving data
     */
    public AppController(JsonDAO dao) {
        this.dao = dao;
        this.csvExporter = new JsonToCSVExporter();
        this.xmlExporter = new JsonToXMLExporter();
        this.movieService = new MovieService();
        this.recommendationService = new RecommendationService();
        this.authController = Main.authCtrl;
        loadData();
    }

    /**
     * Sets the authentication controller.
     *
     * @param authController the authentication controller to set
     */
    public void setAuthController(AuthController authController) {
        this.authController = authController;
    }

    /**
     * Returns the current authentication controller.
     *
     * @return the authentication controller
     */
    public AuthController getAuthController() {
        return authController;
    }

    /**
     * Returns the data access object used by this controller.
     *
     * @return the {@link JsonDAO}
     */
    public JsonDAO getDao() {
        return dao;
    }

    /**
     * Loads data from the persistence layer into memory (users, movies, ratings).
     */
    private void loadData() {
        this.users = dao.loadUsers();
        this.movies = dao.loadMovies();
        this.ratings = dao.loadRatings();
    }

    /**
     * Adds a new movie to the collection if it does not already exist
     * and the duration is valid.
     *
     * @param id       the unique ID of the movie
     * @param title    the movie title
     * @param genre    the movie genre
     * @param year     the release year
     * @param director the director of the movie
     * @param duration the duration of the movie in hours
     */
    public boolean addMovie(String id, String title, String genre, int year, String director, double duration) {
        if (movies.stream().anyMatch(m -> m.getId().equals(id))) {
            return false;
        }

        if (!Validations.isValidDuration(String.valueOf(duration))) {
            return false;
        }

        Movie movie = new Movie(id, title, genre, year, director, duration);
        movies.add(movie);
        dao.saveMovies(movies);
        
        return true;
    }

    /**
     * Returns a string representation of all movies.
     *
     * @return the movies as a formatted string
     */
    public String getMovies() {
        String moviesText = "";

        for (Movie movie : movies) {
            moviesText += movie.toString();
        }

        return moviesText;
    }

    /**
     * Allows a user to rate a movie with stars. If the user already rated
     * the movie, the rating is updated.
     *
     * @param user    the user giving the rating
     * @param movieId the ID of the movie being rated
     * @param stars   the number of stars (1–5)
     */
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

    /**
     * Generates and returns a text-based report including:
     * <ul>
     *     <li>Top 10 highest-rated movies</li>
     *     <li>Top 5 most active users</li>
     *     <li>General statistics</li>
     * </ul>
     *
     * @return the report as a string
     */
    public String getReports() {
        StringBuilder report = new StringBuilder();
        Map<String, Double> averageRatings = movieService.calculateAverageRatings(ratings);
        Map<String, String> movieTitles = movies.stream()
                .collect(Collectors.toMap(Movie::getId, Movie::getTitle));

        report.append("=== " + getKeyResourceBundle("report.topMovies") + " ===\n");

        List<Map.Entry<String, Double>> topMovies = averageRatings.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(10)
                .collect(Collectors.toList());

        if (topMovies.isEmpty()) {
            report.append(getKeyResourceBundle("report.no.rates") + "\n");
        } else {
            for (Map.Entry<String, Double> entry : topMovies) {
                String movieId = entry.getKey();
                double rating = entry.getValue();
                String title = movieTitles.getOrDefault(movieId, getKeyResourceBundle("report.unknow.movie"));
                report.append(String.format("%s - %s: %.2f★%n", title, getKeyResourceBundle("report.rate"), rating));
            }
        }

        report.append("\n=== " + getKeyResourceBundle("report.activeUsers") + " ===\n"); // USUARIOS MÁS ACTIVOS (Top 5)
        List<String> activeUsers = movieService.getMostActiveUsers(ratings, 5);
        if (activeUsers.isEmpty()) {
            report.append(getKeyResourceBundle("report.no.users") + "\n");
        } else {
            for (String userId : activeUsers) {
                Optional<User> user = users.stream()
                        .filter(u -> u.getId().equals(userId))
                        .findFirst();
                if (user.isPresent()) {
                    long ratingCount = ratings.stream()
                            .filter(r -> r.getUserId().equals(userId))
                            .count();
                    report.append(String.format("%s (%s) - %d %s%n",
                            user.get().getName(), user.get().getId(), ratingCount, getKeyResourceBundle("report.rates"))); 
                            // Cambiar de idiioma la palabra "calificacion"
                }
            }
        }

        report.append("\n=== " + getKeyResourceBundle("report.statistics") + " ===\n"); // ESTADÍSTICAS GENERALES
        report.append(String.format("%s %d%n", getKeyResourceBundle("report.movies.total"), movies.size()));
        report.append(String.format("%s %d%n", getKeyResourceBundle("report.users.total"), users.size()));
        report.append(String.format("%s %d%n", getKeyResourceBundle("report.rates.total"), ratings.size()));

        if (!ratings.isEmpty()) {
            double averageAllRatings = ratings.stream()
                    .mapToInt(Rating::getStars)
                    .average()
                    .orElse(0.0);
            report.append(String.format("%s %.2f★%n", getKeyResourceBundle("report.average.grade")
                , averageAllRatings));

            Map<String, Long> ratingCounts = ratings.stream()
                    .collect(Collectors.groupingBy(Rating::getMovieId, Collectors.counting()));

            Optional<Map.Entry<String, Long>> mostRated = ratingCounts.entrySet().stream()
                    .max(Map.Entry.comparingByValue());

            if (mostRated.isPresent()) {
                String movieId = mostRated.get().getKey();
                long count = mostRated.get().getValue();
                String title = movieTitles.getOrDefault(movieId, getKeyResourceBundle("report.unknow.movie"));
                report.append(String.format("%s %s (%d %s)%n"
                    , getKeyResourceBundle("report.most.rated.movie"), title, count, getKeyResourceBundle("report.rates")));
            }
        } else {
            report.append(getKeyResourceBundle("report.no.rates.statistics") + "\n");
        }

        return report.toString();
    }
    
    /**
     * This method allows you to obtain program statistics
     * 
     * @return String statistics in text 
     */
    
    public String getStatistics() {
        StringBuilder statistics = new StringBuilder();

        Map<String, String> movieTitles = movies.stream()
                .collect(Collectors.toMap(Movie::getId, Movie::getTitle));

        statistics.append("\n=== " + getKeyResourceBundle("report.statistics") + " ===\n"); // ESTADÍSTICAS GENERALES
        statistics.append(String.format("%s %d%n", getKeyResourceBundle("report.movies.total"), movies.size()));
        statistics.append(String.format("%s %d%n", getKeyResourceBundle("report.users.total"), users.size()));
        statistics.append(String.format("%s %d%n", getKeyResourceBundle("report.rates.total"), ratings.size()));

        if (!ratings.isEmpty()) {
            double averageAllRatings = ratings.stream()
                    .mapToInt(Rating::getStars)
                    .average()
                    .orElse(0.0);
            statistics.append(String.format("%s %.2f★%n", getKeyResourceBundle("report.average.grade")
                , averageAllRatings));

            Map<String, Long> ratingCounts = ratings.stream()
                    .collect(Collectors.groupingBy(Rating::getMovieId, Collectors.counting()));

            Optional<Map.Entry<String, Long>> mostRated = ratingCounts.entrySet().stream()
                    .max(Map.Entry.comparingByValue());

            if (mostRated.isPresent()) {
                String movieId = mostRated.get().getKey();
                long count = mostRated.get().getValue();
                String title = movieTitles.getOrDefault(movieId, getKeyResourceBundle("report.unknow.movie"));
                statistics.append(String.format("%s %s (%d %s)%n"
                    , getKeyResourceBundle("report.most.rated.movie"), title, count, getKeyResourceBundle("report.rates")));
            }
        } else {
            statistics.append(getKeyResourceBundle("report.no.rates.statistics") + "\n");
        }

        return statistics.toString();
    }

    /**
     * Return a Map with the user ids and their amount of rates
     * @return
     */
    public Map<String, Long> getRatesCountTopUsers() {
        List<String> activeUsers = movieService.getMostActiveUsers(ratings, 5);
        Map<String, Long> mapActiveUsers = new HashMap<>();

        activeUsers.forEach(userId -> mapActiveUsers.put(userId, ratings.stream()
            .filter(r -> r.getUserId().equals(userId)).count()));

        return mapActiveUsers;
    }

    /**
     * This return a Map with ids and average of top 10 most rated movies
     * @return
     */
    public Map<String, Double> getTop10AverageMovies(){
        Map<String, Double> averageRatings = movieService.calculateAverageRatings(ratings);

        return averageRatings.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(10).collect(Collectors.toMap(k -> k.getKey(), v -> v.getValue())); // Return map top 10 most
                                                    // rated movies with their average rates and ids
    }

    /**
     * This method return the top 10 of most rated movies
     * @return
     */
    public List<Movie> getTop10MostRatedMovies(){
        Map<String, Double> averageRatings = movieService.calculateAverageRatings(ratings);

        List<Map.Entry<String, Double>> topMovies = averageRatings.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(10)
                .collect(Collectors.toList());

        if (topMovies.isEmpty()) {
            return null;
        } else {
            return topMovies.stream().map(topMovie -> {
                for (Movie m : movies) {
                    if (m.getId().equals(topMovie.getKey())) return m;
                }
                return null;
            }).collect(Collectors.toList());
        }


    }

    /**
     * Return top 5 most active users
     */
    public List<User> getTop5MostActiveUsers(){
        return movieService.getMostActiveUsers(ratings, 5).stream().map(userId -> {
            for (User user : users) {
                if (user.getId().equals(userId)) return user;
            }
            return null;
        }).collect(Collectors.toList());

    }

    /**
     * Shows personalized movie recommendations for the given user.
     *
     * @param user the user to generate recommendations for
     * @return a string containing the recommendations
     */
    public String showRecommendations(User user) {
		loadData();
		
        Map<String, Double> recommendations = recommendationService.getRecommendations(
                user.getId(), 
                ratings, 
                10
        );

        Map<String, Double> averageRatings = movieService.calculateAverageRatings(ratings);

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

    /**
     * Edits the profile of a user, updating ID, name, email, and password.
     *
     * @param user the user to edit
     * @param data an array containing currentId, newId, newName, newEmail, newPassword
     * @return a message indicating success or failure
     */
    public String editProfile(User user, String[] data) {
        String currentId = data[0];
        String newId = data[1];
        String newName = data[2];
        String newEmail = data[3];
        String newPassword = data[4];

        if (!currentId.equals(user.getId())) {
            return "El ID actual no coincide";
        }

        if (newId.isEmpty()) newId = user.getId();
        if (newName.isEmpty()) newName = user.getName();
        if (newEmail.isEmpty()) newEmail = user.getEmail();
        if (newPassword.isEmpty()) newPassword = user.getPassword();

        if (authController.updateUserInformation(currentId, newId, newName, newEmail, newPassword)) {
            if (!currentId.equals(newId)) {
                for (Rating rating : ratings) {
                    if (rating.getUserId().equals(currentId)) {
                        rating.setUserId(newId);
                    }
                }
                dao.saveRatings(ratings);
                csvExporter.exportAllToCSV();
				xmlExporter.exportAllToXML();
            }

            loadData();

            return "Información actualizada correctamente";
        } else {
            return "Error al actualizar la información. Verifique que el nuevo ID o correo no estén en uso.";
        }
    }

    /**
     * Edits movie details such as title, genre, year, director, and duration.
     *
     * @param id          the ID of the movie to edit
     * @param title       the new title
     * @param genre       the new genre
     * @param yearStr     the new year as string
     * @param director    the new director
     * @param durationStr the new duration as string
     * @return a message indicating success or failure
     */
    public String editMovie(
            String id,
            String title,
            String genre,
            String yearStr,
            String director,
            String durationStr
    ) {
        Optional<Movie> movieOpt = movies.stream().filter(m -> m.getId().equals(id)).findFirst();
        if (movieOpt.isEmpty()) { //Retorna que la pelicula no fue encontrada
            return Main.english ? Main.bundleEn.getString("movie.notfound"): Main.bundleEs.getString("movie.notfound");
        }

        Movie movie = movieOpt.get();

        if (!title.isEmpty()) movie.setTitle(title);

        if (!genre.isEmpty()) movie.setGenre(genre);

        if (!yearStr.isEmpty()) {
            try {
                int year = Integer.parseInt(yearStr);
                movie.setYear(year);
            } catch (NumberFormatException e) { // Por si formato de año invalido
                return Main.english ? Main.bundleEn.getString("error.format.invalidYear"): Main.bundleEs.getString("error.format.invalidYear");
            }
        }

        if (!director.isEmpty()) movie.setDirector(director);

        if (!durationStr.isEmpty()) {
            try {
                double duration = Double.parseDouble(durationStr);
                movie.setDuration(duration);
            } catch (NumberFormatException e) { // Por si formato de duracion invalida
                return Main.english ? Main.bundleEn.getString("error.format.invalidDuration"): Main.bundleEs.getString("error.format.invalidDuration");
            }
        }

        dao.saveMovies(movies);
        return "";
    }
    /**
     * Export all to CSV and XML
     * 
     * @return true if all was ok, if false all was not ok 
     * */
    public boolean exportAllToCSVAndXML(){
		if(!csvExporter.exportAllToCSV() || !xmlExporter.exportAllToXML()){
			return false;
		}
		return true;
	}

    /**
     * Deletes a movie by ID, also removing its ratings.
     *
     * @param id the ID of the movie to delete
     * @return true if the movie was deleted, false otherwise
     */
    public boolean deleteMovie(String id) {
        boolean removed = movies.removeIf(m -> m.getId().equals(id));

        if (removed) {
            ratings.removeIf(r -> r.getMovieId().equals(id));
            dao.saveMovies(movies);
            dao.saveRatings(ratings);
            csvExporter.exportAllToCSV();
			xmlExporter.exportAllToXML();
            return true;
        } else {
            return false;
        }
    }
    /**
     * Returns a boolean.
     *
     * @return boolean starts validation.
     */
    public boolean startsValidation(int starts){
		return Validations.isValidStars(starts);
	}

    /**
     * Returns a list of all movies.
     *
     * @return the list of movies
     */
    public List<Movie> getAllMovies() {
        return new ArrayList<>(movies);
    }

    /**
     * Returns a list of all users.
     *
     * @return the list of users
     */
    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }

    /**
     * Returns a list of all ratings.
     *
     * @return the list of ratings
     */
    public List<Rating> getAllRatings() {
        return new ArrayList<>(ratings);
    }

    /**
     * Retrieves a movie by its ID.
     *
     * @param movieId the ID of the movie
     * @return an {@link Optional} containing the movie if found
     */
    public Optional<Movie> getMovieById(String movieId) {
        return movies.stream()
                .filter(m -> m.getId().equals(movieId))
                .findFirst();
    }

    /**
     * Retrieves a user by their ID.
     *
     * @param userId the ID of the user
     * @return an {@link Optional} containing the user if found
     */
    public Optional<User> getUserById(String userId) {
        return users.stream()
                .filter(u -> u.getId().equals(userId))
                .findFirst();
    }

    /**
     * This method return the value of i18n key
     */
    public String getKeyResourceBundle(String key){
        return Main.english == true ? Main.bundleEn.getString(key) : Main.bundleEs.getString(key);
    }
}
