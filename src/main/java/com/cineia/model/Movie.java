package com.cineia.model;

public class Movie {
    private String id;
    private String title;
    private String genre;
    private int year;
    private String director;
    private Double duration;

    public Movie() {}

    public Movie(String id, String title, String genre, int year, String director, Double duration) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.year = year;
        this.director = director;
        this.duration = duration != null ? duration : 0.0;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }

    public Double getDuration() { 
        return duration != null ? duration : 0.0; 
    }

    public void setDuration(Double duration) { 
        this.duration = duration != null ? duration : 0.0; 
    }
    
    @Override
    public String toString(){
        return "\nId: "+id+"\n"+
                "Title: "+title+"\n"+
                "Genre: "+genre+"\n"+
                "Year: "+year+"\n"+
                "Director: "+director+"\n"+
                "Duration: "+duration;
    }
}


