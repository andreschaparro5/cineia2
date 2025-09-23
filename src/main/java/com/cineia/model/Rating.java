package com.cineia.model;

public class Rating {
    private String userId;
    private String movieId;
    private int stars;

    public Rating() {}

    public Rating(String userId, String movieId, int stars) {
        this.userId = userId;
        this.movieId = movieId;
        this.stars = stars;
    }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getMovieId() { return movieId; }
    public void setMovieId(String movieId) { this.movieId = movieId; }

    public int getStars() { return stars; }
    public void setStars(int stars) { this.stars = stars; }
}
