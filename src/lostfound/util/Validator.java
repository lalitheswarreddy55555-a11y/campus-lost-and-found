package lostfound.util;

import lostfound.exceptions.InvalidInputException;

public class Validator {
    public static void requireNonEmpty(String value, String field) throws InvalidInputException {
        if (value == null || value.trim().isEmpty())
            throw new InvalidInputException(field + " cannot be empty.");
    }

    public static void validateEmail(String email) throws InvalidInputException {
        if (!email.matches("^[\\w.%+-]+@[\\w.-]+\\.[A-Za-z]{2,}$"))
            throw new InvalidInputException("Invalid e-mail address.");
    }

    public static void validatePassword(String password) throws InvalidInputException {
        if (password == null || password.length() < 6)
            throw new InvalidInputException("Password must be at least 6 characters.");
        if (!password.matches(".*[A-Za-z].*") || !password.matches(".*\\d.*"))
            throw new InvalidInputException("Password must contain letters and numbers.");
    }

    public static void requireMinLength(String value, int min, String field) throws InvalidInputException {
        if (value == null || value.trim().length() < min)
            throw new InvalidInputException(field + " must be at least " + min + " characters.");
    }
}