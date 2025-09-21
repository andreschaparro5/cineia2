package com.cineia.model;

public class Calificacion {
    private String userId;
    private String movieId;
    private int estrellas;

    public Calificacion() {}

    public Calificacion(String userId, String movieId, int estrellas) {
        this.userId = userId;
        this.movieId = movieId;
        this.estrellas = estrellas;
    }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getMovieId() { return movieId; }
    public void setMovieId(String movieId) { this.movieId = movieId; }

    public int getEstrellas() { return estrellas; }
    public void setEstrellas(int estrellas) { this.estrellas = estrellas; }
}
