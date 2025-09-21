package com.cineia.model;

public class Recomendacion {
    private String idPelicula;
    private double puntuacion;

    public Recomendacion() {}

    public Recomendacion(String idPelicula, double puntuacion) {
        this.idPelicula = idPelicula;
        this.puntuacion = puntuacion;
    }

    public String getIdPelicula() { 
        return idPelicula; 
    }

    public void setIdPelicula(String idPelicula) { 
        this.idPelicula = idPelicula; 
    }

    public double getPuntuacion() { 
        return puntuacion; 
    }

    public void setPuntuacion(double puntuacion) {
        this.puntuacion = puntuacion; 
    }
}

