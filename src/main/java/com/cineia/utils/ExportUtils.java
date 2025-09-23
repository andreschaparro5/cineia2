package com.cineia.utils;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Path;
import java.util.List;

import com.cineia.model.Movie;

public class ExportUtils {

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

    private static String escape(String s) {
        if (s == null) return "";
        return s.replace(",", "").replace("<", "").replace(">", "");
    }
}