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

    /**
     * Esta funcion obtienelos ratings del usuario especificado en el userId
     * @param userId
     * @param ratings
     * @return
     */
    private Map<String, Integer> getUserRatingMap(String userId, List<Calificacion> ratings) {
        Map<String, Integer> userRatings = new HashMap<>();
        for (Calificacion rating : ratings) {
            if (rating.getUserId().equals(userId)) {
                userRatings.put(rating.getMovieId(), rating.getEstrellas());
            }
        }
        return userRatings;
    }

    /**
     * 
     * @param targetUserId
     * @param ratings
     * @param topN
     * @return
     */
    public Map<String, Double> getRecommendations(String targetUserId, 
                                                  List<Calificacion> ratings, 
                                                  int topN) {
        Map<String, Double> predictions = new HashMap<>();

        // Obtener todas las películas existentes
        Set<String> allMovies = new HashSet<>();
        for (Calificacion rating : ratings) {
            allMovies.add(rating.getMovieId());
        }

        // Obtener películas que el usuario objetivo ya ha calificado
        Map<String, Integer> targetUserRatings = getUserRatingMap(targetUserId, ratings);
        Set<String> seenMovies = targetUserRatings.keySet();

        // Obtener películas no vistas
        Set<String> unseenMovies = new HashSet<>(allMovies);
        unseenMovies.removeAll(seenMovies);

        if (unseenMovies.isEmpty()) {
            return predictions; // No hay películas para recomendar
        }

        // Obtener todos los otros usuarios
        Set<String> otherUserIds = new HashSet<>();
        for (Calificacion rating : ratings) {
            String userId = rating.getUserId();
            if (!userId.equals(targetUserId)) {
                otherUserIds.add(userId);
            }
        }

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

            for (Map.Entry<String, Double> entry : userSimilarities.entrySet()) {
                String otherUserId = entry.getKey();
                double similarity = entry.getValue();

                Integer otherUserRating = null;
                for (Calificacion rating : ratings) {
                    if (rating.getUserId().equals(otherUserId) && rating.getMovieId().equals(movieId)) {
                        otherUserRating = rating.getEstrellas();
                        break;
                    }
                }

                if (otherUserRating != null) {
                    numerator += similarity * otherUserRating;
                    denominator += Math.abs(similarity);
                }
            }

            if (denominator > 0) {
                double predictedRating = numerator / denominator;
                predictions.put(movieId, predictedRating);
            }
        }

        // Ordenar por calificación predicha descendente y limitar a topN
        List<Map.Entry<String, Double>> sortedPredictions = new ArrayList<>(predictions.entrySet());
        sortedPredictions.sort((e1, e2) -> Double.compare(e2.getValue(), e1.getValue()));

        Map<String, Double> topPredictions = new LinkedHashMap<>();
        int count = 0;
        for (Map.Entry<String, Double> entry : sortedPredictions) {
            if (count >= topN) {
                break;
            }
            topPredictions.put(entry.getKey(), entry.getValue());
            count++;
        }

        return topPredictions;
    }
}