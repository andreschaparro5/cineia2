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
        // Create a time map to group ratings by movie
        Map<String, List<Integer>> temp = new HashMap<>();
        
        // Iterate over each rating in the list
        for (Rating c : ratings) {
            // If the movie does not exist on the map, create a new entry
            if (!temp.containsKey(c.getMovieId())) {
                temp.put(c.getMovieId(), new ArrayList<>());
            }
            // Adds the rating (stars) to the corresponding movie list
            temp.get(c.getMovieId()).add(c.getStars());
        }
        
        // Create a map to store the calculated averages
        Map<String, Double> avg = new HashMap<>();
        
        // Iterates over each entry in the temporal map
        for (Map.Entry<String, List<Integer>> e : temp.entrySet()) {
            // Calculate the rating average for each movie
            // Convert list of integers to DoubleStream, calculate average
            // and if there are no values, it returns 0.0
            avg.put(e.getKey(), e.getValue().stream().mapToDouble(i -> i).average().orElse(0.0));
        }
        // Returns the map with the calculated averages
        return avg;
    }

    /**
     * This get the movies most rated, limited by topN
     * @param ratings list of ratings in the rating.json
     * @param topN limit of rates for get
     * @return list of movies more rate
     */
    public List<String> getTopRatedMovies(List<Rating> ratings, int topN) {
        // Use Stream API to process the data:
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
        // Group the ratings by user and count how many each one made
        Map<String, Long> userRatingCounts = ratings.stream()
                .collect(Collectors.groupingBy(Rating::getUserId, Collectors.counting()));
        
        // Process the count map:
        return userRatingCounts.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(topN)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    /**
     * Gets all ratings for a specific user
     * @param userId ID of the user to search
     * @param ratings full list of ratings
     * @return user rating list
     */
    public List<Rating> getUserRatings(String userId, List<Rating> ratings) {
        return ratings.stream()
                .filter(r -> r.getUserId().equals(userId))
                .collect(Collectors.toList());
    }

    /**
     * Check if a user has already rated a specific movie
     * @param userId ID of the user to verify
     * @param movieId ID of the movie to verify
     * @param ratings full list of ratings
     * @return true if the user has already rated the movie, false otherwise
     */
    public boolean hasUserRatedMovie(String userId, String movieId, List<Rating> ratings) {
        return ratings.stream()
                .anyMatch(r -> r.getUserId().equals(userId) && r.getMovieId().equals(movieId));
    }
}
