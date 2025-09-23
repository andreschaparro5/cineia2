package com.cineia.utils;

import java.util.List;
import java.util.regex.Pattern;

public class Validations {
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    public static boolean isValidDuration(String hours) {
        try {
            double hoursD = Double.parseDouble(hours);
            return hoursD > 0.0;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean isValidStars(int stars) {
        return stars >= 1 && stars <= 5;
    }

    public static boolean areInputsValid(String[] inputs) {
        for(String input: inputs) {
            if(input == null) return false;
            if(input.isBlank()) return false;
            if(input.isEmpty()) return false;
        }
        return true;
    }

    public static boolean isValidYear(String year) {
        try {
            Integer.parseInt(year);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}

