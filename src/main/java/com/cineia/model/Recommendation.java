package com.cineia.model;

public class Recommendation {
    private String movieId;
    private double score;

    public Recommendation() {}

    public Recommendation(String movieId, double score) {
        this.movieId = movieId;
        this.score = score;
    }

    public String getMovieId() { 
        return movieId; 
    }

    public void setMovieId(String movieId) { 
        this.movieId = movieId; 
    }

    public double getScore() { 
        return score; 
    }

    public void setScore(double score) {
        this.score = score; 
    }
}
