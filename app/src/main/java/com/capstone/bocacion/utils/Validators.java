package com.capstone.bocacion.utils;

import android.util.Patterns;

public class Validators {

    public static boolean isValidEmail(String email) {
        return email != null && Patterns.EMAIL_ADDRESS.matcher(email).matches() && email.endsWith("@upn.pe");
    }

    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= 6;
    }

    public static boolean isValidDNI(String dni) {
        return dni != null && dni.matches("\\d{8}");
    }

    public static boolean isValidPhone(String phone) {
        return phone != null && phone.matches("\\d{9}");
    }

    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

    public static boolean passwordsMatch(String p1, String p2) {
        return p1 != null && p1.equals(p2);
    }

}