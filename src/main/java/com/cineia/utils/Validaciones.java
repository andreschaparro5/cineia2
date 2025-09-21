package com.cineia.utils;

import java.util.regex.Pattern;

public class Validaciones {
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    public static boolean emailValido(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    public static boolean duracionValida(double horas) {
        return horas > 0.0;
    }

    public static boolean estrellasValida(int e) {
        return e >= 1 && e <= 5;
    }
}

