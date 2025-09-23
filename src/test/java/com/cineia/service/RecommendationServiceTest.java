package com.cineia.service;

import com.cineia.model.Rating;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class RecommendationServiceTest {

    private RecommendationService recommendationService;
    private List<Rating> ratings;

    @BeforeEach
    void setUp() {
        recommendationService = new RecommendationService();
        
        ratings = Arrays.asList(
            new Rating("user1", "movie1", 5),
            new Rating("user1", "movie2", 3),
            new Rating("user1", "movie3", 4),
            new Rating("user2", "movie1", 4),
            new Rating("user2", "movie2", 2),
            new Rating("user2", "movie4", 5),
            new Rating("user3", "movie1", 3),
            new Rating("user3", "movie3", 5),
            new Rating("user3", "movie5", 4)
        );
    }

    @Test
    void testCalculateCosineSimilarity_UsersWithCommonMovies() {
        String user1 = "user1";
        String user2 = "user2";
        
        double similarity = recommendationService.calculateCosineSimilarity(user1, user2, ratings);
        
        assertEquals(0.997, similarity, 0.01);
    }

    @Test
    void testCalculateCosineSimilarity_UsersWithNoCommonMovies() {
        String user1 = "user1";
        String user3 = "user3";
        
        double similarity = recommendationService.calculateCosineSimilarity(user1, user3, ratings);
        
        assertEquals(0.938, similarity, 0.01);
    }

    @Test
    void testCalculateCosineSimilarity_SameUser() {
        String user1 = "user1";
        
        double similarity = recommendationService.calculateCosineSimilarity(user1, user1, ratings);
        
        assertEquals(1.0, similarity, 0.001);
    }

    @Test
    void testGetRecommendations_UserHasSeenAllMovies() {
        List<Rating> allMoviesRated = Arrays.asList(
            new Rating("user1", "movie1", 5),
            new Rating("user1", "movie2", 3),
            new Rating("user2", "movie1", 4),
            new Rating("user2", "movie2", 2)
        );
        
        Map<String, Double> recommendations = recommendationService.getRecommendations("user1", allMoviesRated, 3);
        
        assertTrue(recommendations.isEmpty());
    }

    @Test
    void testGetRecommendations_NoOtherUsers() {
        List<Rating> singleUserRatings = Arrays.asList(
            new Rating("user1", "movie1", 5),
            new Rating("user1", "movie2", 3)
        );
        
        Map<String, Double> recommendations = recommendationService.getRecommendations("user1", singleUserRatings, 3);
        
        assertTrue(recommendations.isEmpty());
    }

    @Test
    void testGetRecommendations_RecommendationsOrderedByRating() {
        // Given
        String targetUser = "user1";
        int topN = 3;
        
        // When
        Map<String, Double> recommendations = recommendationService.getRecommendations(targetUser, ratings, topN);
        
        // Then - Las recomendaciones deberían estar ordenadas descendentemente por rating
        if (recommendations.size() > 1) {
            Double previousRating = null;
            for (Double rating : recommendations.values()) {
                if (previousRating != null) {
                    assertTrue(previousRating >= rating, 
                        "Las recomendaciones deberían estar ordenadas descendentemente");
                }
                previousRating = rating;
            }
        }
    }

    @Test
    void testGetUserRatingMap() {
        String userId = "user1";
        
        Map<String, Integer> userRatings = recommendationService.getUserRatingMap(userId, ratings);
        
        assertEquals(3, userRatings.size());
        assertEquals(5, userRatings.get("movie1"));
        assertEquals(3, userRatings.get("movie2"));
        assertEquals(4, userRatings.get("movie3"));
        assertNull(userRatings.get("movie4")); // No calificada por user1
    }
}