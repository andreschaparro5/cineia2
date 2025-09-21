package com.cineia.utils;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Path;
import java.util.List;

import com.cineia.model.Pelicula;

public class ExportUtils {

    public static void exportMoviesToCSV(List<Pelicula> movies, Path out) throws IOException {
        try (PrintWriter pw = new PrintWriter(out.toFile())) {
            pw.println("id,titulo,genero,anio,director,duracion");
            for (Pelicula m : movies) {
                pw.printf("%s,%s,%s,%d,%s,%.2f%n",
                        m.getId(),
                        escape(m.getTitulo()),
                        escape(m.getGenero()),
                        m.getAnio(),
                        escape(m.getDirector()),
                        m.getDuracion());
            }
        }
    }

    public static void exportMoviesToXML(List<Pelicula> movies, Path out) throws IOException {
        try (PrintWriter pw = new PrintWriter(out.toFile())) {
            pw.println("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
            pw.println("<movies>");
            for (Pelicula m : movies) {
                pw.println("  <movie>");
                pw.printf("    <id>%s</id>%n", m.getId());
                pw.printf("    <title>%s</title>%n", escape(m.getTitulo()));
                pw.printf("    <genre>%s</genre>%n", escape(m.getGenero()));
                pw.printf("    <year>%d</year>%n", m.getAnio());
                pw.printf("    <director>%s</director>%n", escape(m.getDirector()));
                pw.printf("    <duration>%.2f</duration>%n", m.getDuracion());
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