package com.cineia.model;

public class Pelicula {
    private String id;
    private String titulo;
    private String genero;
    private int anio;
    private String director;
    private Double duracion;

    public Pelicula() {}

    public Pelicula(String id, String titulo, String genero, int anio, String director, Double duracion) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.anio = anio;
        this.director = director;
        this.duracion = duracion != null ? duracion : 0.0;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }

    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }

    public Double getDuracion() { 
        return duracion != null ? duracion : 0.0; 
    }

    public void setDuracion(Double duracion) { 
        this.duracion = duracion != null ? duracion : 0.0; 
    }
    
    @Override
    public String toString(){
		return "\nId: "+id+"\n"+
				"Title: "+titulo+"\n"+
				"Genre: "+genero+"\n"+
				"Year: "+anio+"\n"+
				"Director: "+director+"\n"+
				"Duration: "+duracion;
	}
}


