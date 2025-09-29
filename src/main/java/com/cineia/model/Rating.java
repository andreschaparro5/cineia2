package com.cineia.model;

/**
 * The Rating class represents a user's rating for a specific movie. 
 * It encapsulates the user's unique identifier, the movie's unique 
 * identifier, and the rating score given by the user in stars.
 */
public class Rating {
    private String userId; // The unique identifier for the user who rated the movie
    private String movieId; // The unique identifier for the movie being rated
    private int stars; // The rating score given by the user, typically between 1 and 5

    /**
     * Default constructor for the Rating class.
     */
    public Rating() {}

    /**
     * Constructs a Rating with the specified user ID, movie ID, and star rating.
     * 
     * @param userId The unique identifier for the user who rated the movie.
     * @param movieId The unique identifier for the movie being rated.
     * @param stars The rating score given by the user, typically between 1 and 5.
     */
    public Rating(String userId, String movieId, int stars) {
        this.userId = userId;
        this.movieId = movieId;
        this.stars = stars;
    }

    /**
     * Returns the unique identifier of the user who rated the movie.
     * 
     * @return The user's ID.
     */
    public String getUserId() { return userId; }

    /**
     * Sets the unique identifier of the user who rated the movie.
     * 
     * @param userId The new ID for the user.
     */
    public void setUserId(String userId) { this.userId = userId; }

    /**
     * Returns the unique identifier of the movie being rated.
     * 
     * @return The movie's ID.
     */
    public String getMovieId() { return movieId; }

    /**
     * Sets the unique identifier of the movie being rated.
     * 
     * @param movieId The new ID for the movie.
     */
    public void setMovieId(String movieId) { this.movieId = movieId; }

    /**
     * Returns the rating score given by the user.
     * 
     * @return The star rating.
     */
    public int getStars() { return stars; }

    /**
     * Sets the rating score given by the user.
     * 
     * @param stars The new star rating.
     */
    public void setStars(int stars) { this.stars = stars; }
}
