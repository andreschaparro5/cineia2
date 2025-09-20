package com.cineia.service;

import com.cineia.model.Calificacion;

import java.util.*;
import java.util.stream.Collectors;

public class MovieService {

    public Map<String, Double> calculateAverageRatings(List<Calificacion> ratings) {
        Map<String, List<Integer>> temp = new HashMap<>();
        for (Calificacion c : ratings) {
            if (!temp.containsKey(c.getMovieId())) {
                temp.put(c.getMovieId(), new ArrayList<>());
            }
            temp.get(c.getMovieId()).add(c.getEstrellas());
        }
        
        Map<String, Double> avg = new HashMap<>();
        for (Map.Entry<String, List<Integer>> e : temp.entrySet()) {
            avg.put(e.getKey(), e.getValue().stream().mapToDouble(i -> i).average().orElse(0.0));
        }
        return avg;
    }

    public List<String> getTopRatedMovies(List<Calificacion> ratings, int topN) {
        return calculateAverageRatings(ratings).entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(topN)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    public List<String> getMostActiveUsers(List<Calificacion> ratings, int topN) {
        Map<String, Long> userRatingCounts = ratings.stream()
                .collect(Collectors.groupingBy(Calificacion::getUserId, Collectors.counting()));
        
        return userRatingCounts.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(topN)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    public List<Calificacion> getUserRatings(String userId, List<Calificacion> ratings) {
        return ratings.stream()
                .filter(r -> r.getUserId().equals(userId))
                .collect(Collectors.toList());
    }

    public boolean hasUserRatedMovie(String userId, String movieId, List<Calificacion> ratings) {
        return ratings.stream()
                .anyMatch(r -> r.getUserId().equals(userId) && r.getMovieId().equals(movieId));
    }
}
