package com.cineia.service;

import com.cineia.model.Calificacion;

import java.util.*;
import java.util.stream.Collectors;

public class RecommendationService {

    public double calculateCosineSimilarity(String userId1, String userId2, List<Calificacion> ratings) {
        // Obtener calificaciones de ambos usuarios
        Map<String, Integer> user1Ratings = getUserRatingMap(userId1, ratings);
        Map<String, Integer> user2Ratings = getUserRatingMap(userId2, ratings);
        
        // Encontrar películas comunes calificadas por ambos usuarios
        Set<String> commonMovies = new HashSet<>(user1Ratings.keySet());
        commonMovies.retainAll(user2Ratings.keySet());
        
        if (commonMovies.isEmpty()) return 0.0;

        double dotProduct = 0.0;
        double norm1 = 0.0;
        double norm2 = 0.0;
        
        for (String movieId : commonMovies) {
            int rating1 = user1Ratings.get(movieId);
            int rating2 = user2Ratings.get(movieId);
            
            dotProduct += rating1 * rating2;
            norm1 += Math.pow(rating1, 2);
            norm2 += Math.pow(rating2, 2);
        }
        
        double denominator = Math.sqrt(norm1) * Math.sqrt(norm2);
        return denominator == 0 ? 0.0 : dotProduct / denominator;
    }

    private Map<String, Integer> getUserRatingMap(String userId, List<Calificacion> ratings) {
        return ratings.stream()
                .filter(r -> r.getUserId().equals(userId))
                .collect(Collectors.toMap(Calificacion::getMovieId, Calificacion::getEstrellas));
    }

    public Map<String, Double> getRecommendations(String targetUserId, 
                                                 List<Calificacion> ratings, 
                                                 int topN) {
        Map<String, Double> predictions = new HashMap<>();
        
        // Obtener todas las películas existentes
        Set<String> allMovies = ratings.stream()
                .map(Calificacion::getMovieId)
                .collect(Collectors.toSet());
        
        // Obtener películas que el usuario objetivo ya ha calificado
        Set<String> seenMovies = getUserRatingMap(targetUserId, ratings).keySet();
        
        // Obtener películas no vistas
        Set<String> unseenMovies = new HashSet<>(allMovies);
        unseenMovies.removeAll(seenMovies);
        
        if (unseenMovies.isEmpty()) {
            return predictions; // No hay películas para recomendar
        }
        
        // Obtener todos los otros usuarios
        Set<String> otherUserIds = ratings.stream()
                .map(Calificacion::getUserId)
                .filter(id -> !id.equals(targetUserId))
                .collect(Collectors.toSet());
        
        // Calcular similitudes con otros usuarios
        Map<String, Double> userSimilarities = new HashMap<>();
        for (String otherUserId : otherUserIds) {
            double similarity = calculateCosineSimilarity(targetUserId, otherUserId, ratings);
            if (similarity > 0) { // Solo considerar similitudes positivas
                userSimilarities.put(otherUserId, similarity);
            }
        }
        
        // Para cada película no vista, predecir la calificación
        for (String movieId : unseenMovies) {
            double numerator = 0.0;
            double denominator = 0.0;
            
            for (String otherUserId : userSimilarities.keySet()) {
                // Obtener calificación del otro usuario para esta película
                Optional<Integer> otherUserRating = ratings.stream()
                        .filter(r -> r.getUserId().equals(otherUserId) && r.getMovieId().equals(movieId))
                        .map(Calificacion::getEstrellas)
                        .findFirst();
                
                if (otherUserRating.isPresent()) {
                    double similarity = userSimilarities.get(otherUserId);
                    numerator += similarity * otherUserRating.get();
                    denominator += Math.abs(similarity);
                }
            }
            
            if (denominator > 0) {
                double predictedRating = numerator / denominator;
                predictions.put(movieId, predictedRating);
            }
        }
        
        // Ordenar por calificación predicha descendente y limitar a topN
        return predictions.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(topN)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
    }
}