package com.cineia.utils;

import java.util.List;
import java.util.regex.Pattern;

public class Validaciones {
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    public static boolean emailValido(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    public static boolean duracionValida(String horas) {  // Valida que sea un string ademas que sea mayor a 0
        try {
            double horasD = Double.parseDouble(horas);
            return horasD > 0.0;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean estrellasValida(int e) {
        return e >= 1 && e <= 5;
    }

    public static boolean entradasValidas(String[] entradas) { // Valida que ninguna entrada sea vacia o nula
        for(String entrada: entradas) {
            if(entrada == null) return false;
            if(entrada.isBlank()) return false;
            if(entrada.isEmpty()) return false;
        }
        return true;
    }

    public static boolean anioValido(String anio) {
        try {
            Integer.parseInt(anio);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}

