package com.cineia.service;

import com.cineia.model.Rating;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MovieServiceAdditionalTest {

    private MovieService movieService = new MovieService();

    @Test
    void testCalculateAverageRatings_DuplicateRatingsSameUser() {
        // GUsuario califica la misma película múltiples veces
        List<Rating> duplicateRatings = Arrays.asList(
            new Rating("user1", "movie1", 5),
            new Rating("user1", "movie1", 3), // Mismo usuario, misma película
            new Rating("user2", "movie1", 4)
        );
        
        var averageRatings = movieService.calculateAverageRatings(duplicateRatings);
        
        assertEquals(1, averageRatings.size());
        assertEquals(4.0, averageRatings.get("movie1"), 0.01); // (5+3+4)/3 = 4.0
    }

    @Test
    void testGetTopRatedMovies_TieInRatings() {
        // Películas con el mismo rating promedio
        List<Rating> tiedRatings = Arrays.asList(
            new Rating("user1", "movie1", 5),
            new Rating("user2", "movie1", 3), // Promedio: 4.0
            new Rating("user3", "movie2", 4),
            new Rating("user4", "movie2", 4), // Promedio: 4.0
            new Rating("user5", "movie3", 5),
            new Rating("user6", "movie3", 3)  // Promedio: 4.0
        );
        
        List<String> topMovies = movieService.getTopRatedMovies(tiedRatings, 3);
        
        // Debería devolver las 3 películas (todas tienen 4.0)
        assertEquals(3, topMovies.size());
        assertTrue(topMovies.contains("movie1"));
        assertTrue(topMovies.contains("movie2"));
        assertTrue(topMovies.contains("movie3"));
    }

    @Test
    void testGetMostActiveUsers_SingleRatingEach() {
        // Todos los usuarios tienen solo 1 rating
        List<Rating> singleRatings = Arrays.asList(
            new Rating("user1", "movie1", 5),
            new Rating("user2", "movie2", 4),
            new Rating("user3", "movie3", 3)
        );
        
        List<String> activeUsers = movieService.getMostActiveUsers(singleRatings, 2);
        
        // Debería devolver 2 usuarios (todos tienen la misma actividad)
        assertEquals(2, activeUsers.size());
    }

    @Test
    void testHasUserRatedMovie_CaseSensitivity() {
        List<Rating> ratings = Arrays.asList(
            new Rating("User1", "Movie1", 5), // Mayúsculas diferentes
            new Rating("user2", "movie2", 4)
        );
        
        // Asumiendo que las comparaciones son case-sensitive
        assertFalse(movieService.hasUserRatedMovie("user1", "Movie1", ratings));
        assertFalse(movieService.hasUserRatedMovie("User1", "movie1", ratings));
    }
}