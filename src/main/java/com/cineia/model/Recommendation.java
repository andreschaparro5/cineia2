package com.cineia.model;

/**
 * The Recommendation class represents a movie recommendation, 
 * encapsulating the movie's unique identifier and a score that 
 * indicates the strength or relevance of the recommendation.
 */
public class Recommendation {
    private String movieId; // The unique identifier for the recommended movie
    private double score; // The score indicating the strength of the recommendation

    /**
     * Default constructor for the Recommendation class.
     */
    public Recommendation() {}

    /**
     * Constructs a Recommendation with the specified movie ID and score.
     * 
     * @param movieId The unique identifier for the recommended movie.
     * @param score The score indicating the strength of the recommendation.
     */
    public Recommendation(String movieId, double score) {
        this.movieId = movieId;
        this.score = score;
    }

    /**
     * Returns the unique identifier of the recommended movie.
     * 
     * @return The movie's ID.
     */
    public String getMovieId() { 
        return movieId; 
    }

    /**
     * Sets the unique identifier of the recommended movie.
     * 
     * @param movieId The new ID for the recommended movie.
     */
    public void setMovieId(String movieId) { 
        this.movieId = movieId; 
    }

    /**
     * Returns the score of the recommendation.
     * 
     * @return The score indicating the strength of the recommendation.
     */
    public double getScore() { 
        return score; 
    }

    /**
     * Sets the score of the recommendation.
     * 
     * @param score The new score for the recommendation.
     */
    public void setScore(double score) {
        this.score = score; 
    }
}
