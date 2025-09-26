package com.cineia.service;

import com.cineia.model.Rating;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Class responsible of manage data of ratings of movies set in the rating.json
 */
public class MovieService {

    /**
     * Method responsible of calculate average of ratings that they were register in
     * the rating.json
     * @param ratings list of ratings
     * @return
     */
    public Map<String, Double> calculateAverageRatings(List<Rating> ratings) {
        // Crea un mapa temporal para agrupar las calificaciones por película
        Map<String, List<Integer>> temp = new HashMap<>();
        
        // Itera sobre cada calificación en la lista
        for (Rating c : ratings) {
            // Si la película no existe en el mapa, crea una nueva entrada
            if (!temp.containsKey(c.getMovieId())) {
                temp.put(c.getMovieId(), new ArrayList<>());
            }
            // Agrega la calificación (estrellas) a la lista de la película correspondiente
            temp.get(c.getMovieId()).add(c.getStars());
        }
        
        // Crea un mapa para almacenar los promedios calculados
        Map<String, Double> avg = new HashMap<>();
        
        // Itera sobre cada entrada del mapa temporal
        for (Map.Entry<String, List<Integer>> e : temp.entrySet()) {
            // Calcula el promedio de calificaciones para cada película
            // Convierte la lista de enteros a DoubleStream, calcula el promedio
            // y si no hay valores, devuelve 0.0
            avg.put(e.getKey(), e.getValue().stream().mapToDouble(i -> i).average().orElse(0.0));
        }
        // Retorna el mapa con los promedios calculados
        return avg;
    }

    /**
     * This get the movies most rated, limited by topN
     * @param ratings list of ratings in the rating.json
     * @param topN limit of rates for get
     * @return list of movies more rate
     */
    public List<String> getTopRatedMovies(List<Rating> ratings, int topN) {
        // Usa Stream API para procesar los datos:
        return calculateAverageRatings(ratings).entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(topN)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    /**
     * This method get list of users that made most rates
     * @param ratings list of rates
     * @param topN limit of rates geted
     * @return list of most active users
     */
    public List<String> getMostActiveUsers(List<Rating> ratings, int topN) {
        // Agrupa las calificaciones por usuario y cuenta cuántas hizo cada uno
        Map<String, Long> userRatingCounts = ratings.stream()
                .collect(Collectors.groupingBy(Rating::getUserId, Collectors.counting()));
        
        // Procesa el mapa de conteos:
        return userRatingCounts.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(topN)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    /**
     * Obtiene todas las calificaciones de un usuario específico
     * @param userId ID del usuario a buscar
     * @param ratings lista completa de calificaciones
     * @return lista de calificaciones del usuario
     */
    public List<Rating> getUserRatings(String userId, List<Rating> ratings) {
        return ratings.stream()
                .filter(r -> r.getUserId().equals(userId))
                .collect(Collectors.toList());
    }

    /**
     * Verifica si un usuario ya calificó una película específica
     * @param userId ID del usuario a verificar
     * @param movieId ID de la película a verificar
     * @param ratings lista completa de calificaciones
     * @return true si el usuario ya calificó la película, false en caso contrario
     */
    public boolean hasUserRatedMovie(String userId, String movieId, List<Rating> ratings) {
        return ratings.stream()
                .anyMatch(r -> r.getUserId().equals(userId) && r.getMovieId().equals(movieId));
    }
}