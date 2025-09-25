package com.cineia.utils;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Path;
import java.util.List;

import com.cineia.model.Movie;

/**
 * Utility class for exporting movie data to different file formats.
 * Provides methods to export lists of movies to CSV and XML formats.
 */
public class ExportUtils {

    /**
     * Exports a list of movies to a CSV (Comma-Separated Values) file.
     * The CSV file will contain a header row and one row per movie with the following columns:
     * id, title, genre, year, director, duration.
     * 
     * @param movies the list of Movie objects to export
     * @param out the output path where the CSV file will be created
     * @throws IOException if an I/O error occurs during file writing
     */
    public static void exportMoviesToCSV(List<Movie> movies, Path out) throws IOException {
        try (PrintWriter pw = new PrintWriter(out.toFile())) {
            pw.println("id,title,genre,year,director,duration");
            
            for (Movie m : movies) {
                pw.printf("%s,%s,%s,%d,%s,%.2f%n",
                        m.getId(),
                        escape(m.getTitle()),
                        escape(m.getGenre()),
                        m.getYear(),
                        escape(m.getDirector()),
                        m.getDuration());
            }
        }
    }

    /**
     * Exports a list of movies to an XML (eXtensible Markup Language) file.
     * The XML file will have a root <movies> element containing <movie> elements for each movie.
     * Each movie element contains child elements for id, title, genre, year, director, and duration.
     * 
     * @param movies the list of Movie objects to export
     * @param out the output path where the XML file will be created
     * @throws IOException if an I/O error occurs during file writing
     */
    public static void exportMoviesToXML(List<Movie> movies, Path out) throws IOException {
        try (PrintWriter pw = new PrintWriter(out.toFile())) {
            pw.println("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
            pw.println("<movies>");
            
            for (Movie m : movies) {
                pw.println("  <movie>");
                pw.printf("    <id>%s</id>%n", m.getId());
                pw.printf("    <title>%s</title>%n", escape(m.getTitle()));
                pw.printf("    <genre>%s</genre>%n", escape(m.getGenre()));
                pw.printf("    <year>%d</year>%n", m.getYear());
                pw.printf("    <director>%s</director>%n", escape(m.getDirector()));
                pw.printf("    <duration>%.2f</duration>%n", m.getDuration());
                pw.println("  </movie>");
            }
            pw.println("</movies>");
        }
    }

    /**
     * Escapes special characters in a string to make it safe for CSV and XML formats.
     * Removes commas (for CSV safety) and angle brackets (for XML safety).
     * 
     * @param s the string to escape, may be null
     * @return the escaped string, or empty string if input is null
     */
    private static String escape(String s) {
        if (s == null) return "";
        return s.replace(",", "").replace("<", "").replace(">", "");
    }
}