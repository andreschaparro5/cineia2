package com.cineia.utils;

import java.util.regex.Pattern;

/**
 * Utility class for validating various types of input data throughout the application.
 * Provides static validation methods for email, duration, ratings, years, and general input fields.
 */
public class Validations {
    
    /**
     * Regular expression pattern for validating email addresses.
     */
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    /**
     * Validates if a string represents a properly formatted email address.
     * 
     * @param email the email string to validate
     * @return true if the email is not null and matches the email pattern, false otherwise
     */
    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    /**
     * Validates if a string represents a valid positive duration in hours.
     * The duration must be a parsable double value greater than 0.
     * 
     * @param hours the string representing hours to validate
     * @return true if the string can be parsed to a positive double value, false otherwise
     */
    public static boolean isValidDuration(String hours) {
        try {
            double hoursD = Double.parseDouble(hours);
            return hoursD > 0.0;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Validates if an integer represents a valid star rating.
     * Star ratings must be between 1 and 5 (inclusive).
     * 
     * @param stars the star rating to validate
     * @return true if stars is between 1 and 5, false otherwise
     */
    public static boolean isValidStars(int stars) {
        return stars >= 1 && stars <= 5;
    }

    /**
     * Validates an array of input strings to ensure they are all non-null and non-empty.
     * Checks each input for null, blank (whitespace only), and empty conditions.
     * 
     * @param inputs the array of strings to validate
     * @return true if all inputs are non-null and contain non-whitespace content, false otherwise
     */
    public static boolean areInputsValid(String[] inputs) {
        for(String input: inputs) {
            if(input == null) return false;
            if(input.isBlank()) return false;
            if(input.isEmpty()) return false;
        }
        return true;
    }

    /**
     * Validates if a string represents a valid integer year.
     * Only checks if the string can be parsed as an integer, without range validation.
     * 
     * @param year the string representing the year to validate
     * @return true if the string can be parsed as an integer, false otherwise
     */
    public static boolean isValidYear(String year) {
        try {
            Integer.parseInt(year);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}