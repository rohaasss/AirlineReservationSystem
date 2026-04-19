package com.airline.util;

public class InputValidator {

    public static boolean isValidEmail(String email) {
        if (email == null || email.isBlank()) return false;
        return email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");
    }

    public static boolean isValidPhone(String phone) {
        if (phone == null || phone.isBlank()) return false;
        return phone.matches("^[+]?[0-9]{7,15}$");
    }

    public static boolean isNotEmpty(String value) {
        return value != null && !value.isBlank();
    }

    public static boolean isPositiveInt(String value) {
        try {
            return Integer.parseInt(value) > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isValidFlightNo(String flightNo) {
        if (flightNo == null || flightNo.isBlank()) return false;
        return flightNo.matches("^[A-Z]{2}\\d{3,4}$");
    }
}
