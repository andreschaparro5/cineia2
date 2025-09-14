package com.cineia.model;

import java.time.LocalDateTime;

/**
 * Modelo de datos para representar un usuario
 */
public class User {
    private String nombre;
    private String email;
    private LocalDateTime fechaCreacion;
    
    // Constructor vacío necesario para Gson
    public User() {
    }
    
    public User(String nombre, String email, LocalDateTime fechaCreacion) {
        this.nombre = nombre;
        this.email = email;
        this.fechaCreacion = fechaCreacion;
    }
    
    // Getters y setters
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }
    
    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
    
    @Override
    public String toString() {
        return "Usuario{" +
                "nombre='" + nombre + '\'' +
                ", email='" + email + '\'' +
                ", fechaCreacion=" + fechaCreacion +
                '}';
    }
}
