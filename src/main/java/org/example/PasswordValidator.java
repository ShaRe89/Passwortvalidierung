package org.example;

public final class PasswordValidator {

    public static boolean hasMinLength(String password, int min) {
        return password.length() >= min;
    }

    public static boolean containsDigit(String password) {
        for (char c : password.toCharArray()) {
            if (c >= '0' && c <= '9') {
                return true;
            }
        }
        return false;
    }

    public static boolean containsUpperAndLower(String password) {
        boolean hasUpper = false;
        boolean hasLower = false;
        for (char c : password.toCharArray()) {
            if (c >= 'A' && c <= 'Z') {
                hasUpper = true;
            }
            if (c >= 'a' && c <= 'z') {
                hasLower = true;
            }
        }
        return hasUpper && hasLower;
    }

    public static boolean isCommonPassword(String password) {
        String[] commonPasswords = {
            "Password123", "Qwerty123", "Admin123"
        };
        for (String common : commonPasswords) {
            if (common.equalsIgnoreCase(password)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isValid(String password) {
        return hasMinLength(password, 8)
            && containsDigit(password)
            && containsUpperAndLower(password)
            && !isCommonPassword(password);
    }

    public static boolean containsSpecialChar(String password, String allowed) {
        for (char c : password.toCharArray()) {
            for (char special : allowed.toCharArray()) {
                if (c == special) {
                    return true;
                }
            }
        }
        return false;
    }


}
