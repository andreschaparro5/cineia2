package com.cineia.service;

import com.cineia.model.Rating;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Service class responsible for generating movie recommendations based on user ratings
 * using collaborative filtering and cosine similarity algorithms.
 */
public class RecommendationService {

    /**
     * Calculates the cosine similarity between two users based on their movie ratings.
     * Cosine similarity measures the cosine of the angle between two rating vectors.
     * 
     * @param userId1 the first user ID to compare
     * @param userId2 the second user ID to compare
     * @param ratings the complete list of all ratings
     * @return a double value between 0.0 and 1.0 representing similarity (1.0 = identical preferences)
     */
    public double calculateCosineSimilarity(String userId1, String userId2, List<Rating> ratings) {
        // Obtener calificaciones de ambos usuarios como mapas [película -> calificación]
        Map<String, Integer> user1Ratings = getUserRatingMap(userId1, ratings);
        Map<String, Integer> user2Ratings = getUserRatingMap(userId2, ratings);
        
        // Encontrar películas comunes calificadas por ambos usuarios
        Set<String> commonMovies = new HashSet<>(user1Ratings.keySet());
        commonMovies.retainAll(user2Ratings.keySet());
        
        // Si no hay películas en común, la similitud es 0
        if (commonMovies.isEmpty()) return 0.0;

        // Variables para calcular la fórmula de similitud del coseno
        double dotProduct = 0.0;  // Producto punto de los vectores de calificación
        double norm1 = 0.0;       // Norma (magnitud) del vector del usuario 1
        double norm2 = 0.0;       // Norma (magnitud) del vector del usuario 2
        
        // Calcular componentes de la fórmula: dotProduct, norm1, norm2
        for (String movieId : commonMovies) {
            int rating1 = user1Ratings.get(movieId);
            int rating2 = user2Ratings.get(movieId);
            
            dotProduct += rating1 * rating2;           // Suma de productos
            norm1 += Math.pow(rating1, 2);            // Suma de cuadrados usuario 1
            norm2 += Math.pow(rating2, 2);            // Suma de cuadrados usuario 2
        }
        
        // Aplicar fórmula: cos(θ) = A·B / (||A|| * ||B||)
        double denominator = Math.sqrt(norm1) * Math.sqrt(norm2);
        return denominator == 0 ? 0.0 : dotProduct / denominator;
    }
    
    /**
     * Convierte las calificaciones de un usuario específico en un mapa para fácil acceso.
     * 
     * @param userId el ID del usuario cuyas calificaciones se buscan
     * @param ratings la lista completa de todas las calificaciones
     * @return un mapa donde la clave es el ID de la película y el valor es la calificación (estrellas)
     */
    public Map<String, Integer> getUserRatingMap(String userId, List<Rating> ratings) {
        return ratings.stream()
                .filter(r -> r.getUserId().equals(userId))  // Filtrar calificaciones del usuario
                .collect(Collectors.toMap(
                    Rating::getMovieId,  // Key: ID de la película
                    Rating::getStars     // Value: calificación en estrellas
                ));
    }

    /**
     * Genera recomendaciones de películas para un usuario objetivo usando filtrado colaborativo.
     * El algoritmo encuentra usuarios similares y predice calificaciones para películas no vistas.
     * 
     * @param targetUserId el ID del usuario para el cual generar recomendaciones
     * @param ratings la lista completa de todas las calificaciones
     * @param topN el número máximo de recomendaciones a devolver
     * @return un mapa ordenado de película ID a calificación predicha, descendente por calificación
     */
    public Map<String, Double> getRecommendations(
        String targetUserId, 
        List<Rating> ratings, 
        int topN
    ) {
        // Mapa para almacenar las predicciones de calificación para cada película
        Map<String, Double> predictions = new HashMap<>();

        // Obtener todas las películas únicas existentes en el sistema
        Set<String> allMovies = ratings.stream()
                .map(Rating::getMovieId)
                .collect(Collectors.toSet());
        
        // Obtener películas que el usuario objetivo ya ha calificado (vistas)
        Set<String> seenMovies = getUserRatingMap(targetUserId, ratings).keySet();
        
        // Obtener películas no vistas por el usuario objetivo
        Set<String> unseenMovies = new HashSet<>(allMovies);
        unseenMovies.removeAll(seenMovies);
        
        // Si no hay películas no vistas, retornar mapa vacío
        if (unseenMovies.isEmpty()) {
            return predictions;
        }
        
        // Obtener todos los otros usuarios (excluyendo al usuario objetivo)
        Set<String> otherUserIds = ratings.stream()
                .map(Rating::getUserId)
                .filter(id -> !id.equals(targetUserId))
                .collect(Collectors.toSet());
        
        // Calcular similitudes con otros usuarios usando cosine similarity
        Map<String, Double> userSimilarities = new HashMap<>();
        for (String otherUserId : otherUserIds) {
            double similarity = calculateCosineSimilarity(targetUserId, otherUserId, ratings);
            if (similarity > 0) { // Solo considerar similitudes positivas
                userSimilarities.put(otherUserId, similarity);
            }
        }
        
        // Para cada película no vista, predecir la calificación basada en usuarios similares
        for (String movieId : unseenMovies) {
            double numerator = 0.0;    // Numerador de la fórmula de predicción
            double denominator = 0.0;  // Denominador de la fórmula de predicción
            
            // Calcular la predicción usando ratings de usuarios similares
            for (String otherUserId : userSimilarities.keySet()) {
                // Buscar la calificación del otro usuario para esta película específica
                Optional<Integer> otherUserRating = ratings.stream()
                        .filter(r -> r.getUserId().equals(otherUserId) && r.getMovieId().equals(movieId))
                        .map(Rating::getStars)
                        .findFirst();
                
                // Si el usuario calificó esta película, usar su rating en el cálculo
                if (otherUserRating.isPresent()) {
                    double similarity = userSimilarities.get(otherUserId);
                    numerator += similarity * otherUserRating.get();  // similitud * rating
                    denominator += Math.abs(similarity);              // suma de similitudes
                }
            }
            
            // Solo calcular predicción si hay suficiente data (denominador > 0)
            if (denominator > 0) {
                double predictedRating = numerator / denominator;
                predictions.put(movieId, predictedRating);
            }
        }
        
        // Ordenar por calificación predicha descendente y limitar a topN recomendaciones
        return predictions.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())  // Orden descendente
                .limit(topN)  // Limitar al número solicitado de recomendaciones
                .collect(Collectors.toMap(
                        Map.Entry::getKey,        // Key: movie ID
                        Map.Entry::getValue,      // Value: predicted rating
                        (e1, e2) -> e1,          // Merge function (no debería haber duplicados)
                        LinkedHashMap::new        // Preservar orden de inserción
                ));
    }
}