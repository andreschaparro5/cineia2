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
        // Get ratings from both users as maps [movie -> rating]
        Map<String, Integer> user1Ratings = getUserRatingMap(userId1, ratings);
        Map<String, Integer> user2Ratings = getUserRatingMap(userId2, ratings);
        
        // Find common movies rated by both users
        Set<String> commonMovies = new HashSet<>(user1Ratings.keySet());
        commonMovies.retainAll(user2Ratings.keySet());
        
        // If there are no movies in common, the similarity is 0
        if (commonMovies.isEmpty()) return 0.0;

        // Variables to calculate the cosine similarity formula
        double dotProduct = 0.0;  // Dot product of rating vectors
        double norm1 = 0.0;       // Norm (magnitude) of user 1 vector
        double norm2 = 0.0;       // Norm (magnitude) of user 2 vector
        
        // Calculate formula components: dotProduct, norm1, norm2
        for (String movieId : commonMovies) {
            int rating1 = user1Ratings.get(movieId);
            int rating2 = user2Ratings.get(movieId);
            
            dotProduct += rating1 * rating2;           // sum of products
            norm1 += Math.pow(rating1, 2);            // Sum of squares user 1
            norm2 += Math.pow(rating2, 2);            // Sum of squares user 2
        }
        
        // Apply formula: cos(θ) = A·B / (||A|| * ||B||)
        double denominator = Math.sqrt(norm1) * Math.sqrt(norm2);
        return denominator == 0 ? 0.0 : dotProduct / denominator;
    }
    
    /**
     * Turn a specific user's ratings into a map for easy access.
     * 
     * @param userId the ID of the user whose qualifications are searched
     * @param ratings the complete list of all ratings
     * @return a map where the key is the movie ID and the value is the rating (stars)
     */
    public Map<String, Integer> getUserRatingMap(String userId, List<Rating> ratings) {
        return ratings.stream()
                .filter(r -> r.getUserId().equals(userId))  // Filter user ratings
                .collect(Collectors.toMap(
                    Rating::getMovieId,  // Key: Movie ID
                    Rating::getStars     // Value: Rating in starts 
                ));
    }

    /**
     * Generate movie recommendations for a target user using collaborative filtering.
     * The algorithm finds similar users and predicts ratings for unwatched movies.
     * 
     * @param targetUserId the ID of the user for which to generate recommendations
     * @param ratings the complete list of all ratings
     * @param topN the maximum number of recommendations to return
     * @return a sorted map from movie ID to predicted rating, descending by rating
     */
    public Map<String, Double> getRecommendations(
        String targetUserId, 
        List<Rating> ratings, 
        int topN
    ) {
        // Map to store rating predictions for each movie
        Map<String, Double> predictions = new HashMap<>();

        // Get all unique movies existing in the system
        Set<String> allMovies = ratings.stream()
                .map(Rating::getMovieId)
                .collect(Collectors.toSet());
        
        // Get movies that the target user has already rated (views)
        Set<String> seenMovies = getUserRatingMap(targetUserId, ratings).keySet();
        
        // Get movies not seen by the target user
        Set<String> unseenMovies = new HashSet<>(allMovies);
        unseenMovies.removeAll(seenMovies);
        
        // If there are no unwatched movies, return empty map
        if (unseenMovies.isEmpty()) {
            return predictions;
        }
        
        // Get all other users (excluding target user)
        Set<String> otherUserIds = ratings.stream()
                .map(Rating::getUserId)
                .filter(id -> !id.equals(targetUserId))
                .collect(Collectors.toSet());
        
        // Calculate similarities with other users using cosine similarity
        Map<String, Double> userSimilarities = new HashMap<>();
        for (String otherUserId : otherUserIds) {
            double similarity = calculateCosineSimilarity(targetUserId, otherUserId, ratings);
            if (similarity > 0) { // Only consider positive similarities
                userSimilarities.put(otherUserId, similarity);
            }
        }
        
        // For each unwatched movie, predict rating based on similar users
        for (String movieId : unseenMovies) {
            double numerator = 0.0;    // Numerator of the prediction formula
            double denominator = 0.0;  // Denominator of the prediction formula
            
            // Calculate prediction using ratings from similar users
            for (String otherUserId : userSimilarities.keySet()) {
                // Find the other user's rating for this specific movie
                Optional<Integer> otherUserRating = ratings.stream()
                        .filter(r -> r.getUserId().equals(otherUserId) && r.getMovieId().equals(movieId))
                        .map(Rating::getStars)
                        .findFirst();
                
                // If the user rated this movie, use their rating in the calculation
                if (otherUserRating.isPresent()) {
                    double similarity = userSimilarities.get(otherUserId);
                    numerator += similarity * otherUserRating.get();  // similitud * rating
                    denominator += Math.abs(similarity);              // sum of similarities
                }
            }
            
            // Only calculate prediction if there is enough data (denominator > 0)
            if (denominator > 0) {
                double predictedRating = numerator / denominator;
                predictions.put(movieId, predictedRating);
            }
        }
        
        // Sort by descending predicted rating and limit to topN recommendations
        return predictions.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())  // Descending order
                .limit(topN)  // Limit to the requested number of recommendations
                .collect(Collectors.toMap(
                        Map.Entry::getKey,        // Key: movie ID
                        Map.Entry::getValue,      // Value: predicted rating
                        (e1, e2) -> e1,          // Merge function (there should be no duplicates)
                        LinkedHashMap::new        // Preserve insertion order
                ));
    }
}
