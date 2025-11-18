package com.cineia.model;

/**
 * Represents a movie entity with attributes such as ID, title, genre,
 * release year, director, and duration.
 */
public class Movie {
    private String id;
    private String title;
    private String genre;
    private int year;
    private String director;
    private Double duration;

    /**
     * Default constructor for creating an empty {@code Movie} instance.
     */
    public Movie() {}

    /**
     * Constructs a {@code Movie} instance with all its attributes.
     *
     * @param id       unique identifier of the movie
     * @param title    title of the movie
     * @param genre    genre of the movie (e.g., Action, Comedy, Drama)
     * @param year     release year of the movie
     * @param director name of the movie's director
     * @param duration duration of the movie in minutes; if {@code null}, defaults to 0.0
     */
    public Movie(String id, String title, String genre, int year, String director, Double duration) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.year = year;
        this.director = director;
        this.duration = duration != null ? duration : 0.0;
    }

    /**
     * Returns the unique identifier of the movie.
     *
     * @return the movie ID
     */
    public String getId() { return id; }

    /**
     * Sets the unique identifier of the movie.
     *
     * @param id the movie ID
     */
    public void setId(String id) { this.id = id; }

    /**
     * Returns the title of the movie.
     *
     * @return the movie title
     */
    public String getTitle() { return title; }

    /**
     * Sets the title of the movie.
     *
     * @param title the movie title
     */
    public void setTitle(String title) { this.title = title; }

    /**
     * Returns the genre of the movie.
     *
     * @return the movie genre
     */
    public String getGenre() { return genre; }

    /**
     * Sets the genre of the movie.
     *
     * @param genre the movie genre
     */
    public void setGenre(String genre) { this.genre = genre; }

    /**
     * Returns the release year of the movie.
     *
     * @return the release year
     */
    public Integer getYear() { return year; }

    /**
     * Sets the release year of the movie.
     *
     * @param year the release year
     */
    public void setYear(int year) { this.year = year; }

    /**
     * Returns the director of the movie.
     *
     * @return the movie director
     */
    public String getDirector() { return director; }

    /**
     * Sets the director of the movie.
     *
     * @param director the movie director
     */
    public void setDirector(String director) { this.director = director; }

    /**
     * Returns the duration of the movie in minutes.
     * If the duration is {@code null}, it defaults to 0.0.
     *
     * @return the movie duration
     */
    public Double getDuration() {
        return duration != null ? duration : 0.0;
    }

    /**
     * Sets the duration of the movie in minutes.
     * If the given value is {@code null}, it defaults to 0.0.
     *
     * @param duration the movie duration
     */
    public void setDuration(Double duration) {
        this.duration = duration != null ? duration : 0.0;
    }

    /**
     * Returns a string representation of the movie,
     * including its ID, title, genre, release year, director, and duration.
     *
     * @return a formatted string containing movie details
     */
    @Override
    public String toString() {
        return "\nId: " + id + "\n" +
               "Title: " + title + "\n" +
               "Genre: " + genre + "\n" +
               "Year: " + year + "\n" +
               "Director: " + director + "\n" +
               "Duration: " + duration;
    }
}
