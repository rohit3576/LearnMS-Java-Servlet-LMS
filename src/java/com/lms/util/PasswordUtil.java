package com.lms.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class PasswordUtil {

    // 🔹 Hash password using SHA-256
    public static String hashPassword(String password) {

        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashedBytes = md.digest(password.getBytes());

            StringBuilder sb = new StringBuilder();
            for (byte b : hashedBytes) {
                sb.append(String.format("%02x", b));
            }

            return sb.toString();

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error hashing password", e);
        }
    }

    // 🔹 Verify password (login)
    public static boolean verifyPassword(String enteredPassword, String storedHash) {
        String hashedInput = hashPassword(enteredPassword);
        return hashedInput.equals(storedHash);
    }
}
