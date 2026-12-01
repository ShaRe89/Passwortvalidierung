package org.example;
import java.util.Set;
import java.util.Locale;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;

public final class PasswordValidator {

	private static final int MIN_LENGTH = 8;

	private static final Set<String> COMMON_PASSWORDS = Set.of(
			"password",
			"password123",
			"qwerty123",
			"admin123",
			"passwort1",
			"12345678",
			"aa345678"
	);

	public static boolean hasMinLength(String password, int min) {
		return password != null && password.length() >= min;
	}

	public static boolean containsDigit(String password) {
		if (password == null) {
			return false;
		}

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

		if (password == null) {
			return false;
		}

		for (char c : password.toCharArray()) {
			if (c >= 'A' && c <= 'Z') {
				hasUpper = true;
			}
			if (c >= 'a' && c <= 'z') {
				hasLower = true;
			}
			if (hasUpper && hasLower) {
				return true;
			}
		}

		return false;
	}

	public static boolean isCommonPassword(String password) {
		return password != null
				&& COMMON_PASSWORDS.contains(password.trim().toLowerCase(Locale.ROOT));
	}

	public static boolean isValid(String password) {
		return hasMinLength(password, MIN_LENGTH)
				&& containsDigit(password)
				&& containsUpperAndLower(password)
				&& !isCommonPassword(password);
	}
	
	public static boolean containsSpecialChar(String password, String allowed) {
        if (password == null || allowed == null) return false;
		for (char c : password.toCharArray()) {
			for (char special : allowed.toCharArray()) {
				if (c == special) {
					return true;
				}
			}
		}
		return false;
	}

	public static boolean isValidWithSpecialChar(String password) {
		return isValid(password)
				&& containsSpecialChar(password, "!@#$%^&*()-_+=?");
	}

	public static String generateSecurePassword(int length, String allowedSpecials) {
		if (length < MIN_LENGTH) {
			throw new IllegalArgumentException("Minimum length is 8");
		}

		if (allowedSpecials == null || allowedSpecials.isEmpty()) {
			throw new IllegalArgumentException("Special characters required");
		}

		for (char c : allowedSpecials.toCharArray()) {
			if ("!@#$%^&*()-_+=?".indexOf(c) == -1) {
				throw new IllegalArgumentException("Invalid special character");
			}
		}

		SecureRandom random = new SecureRandom();

		String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
				+ "abcdefghijklmnopqrstuvwxyz"
				+ "0123456789"
				+ allowedSpecials;

		String password;

		do {
			StringBuilder builder = new StringBuilder();

			for (int i = 0; i < length; i++) {
				builder.append(characters.charAt(random.nextInt(characters.length())));
			}

			password = builder.toString();

		} while (!isValidWithSpecialChar(password));

		return password;
	}

	public static ValidationResult validate(String password) {
		List<String> reasons = new ArrayList<>();

		if (!hasMinLength(password, MIN_LENGTH)) {
			reasons.add("Minimum length is 8 characters.");
		}

		if (!containsDigit(password)) {
			reasons.add("At least one digit required.");
		}

		if (!containsUpperAndLower(password)) {
			reasons.add("Uppercase and lowercase letters required.");
		}

		if (isCommonPassword(password)) {
			reasons.add("Password is too common.");
		}

		return new ValidationResult(reasons.isEmpty(), List.copyOf(reasons));
	}

	public static boolean hasMinCharacterGroups(String password, int minGroups) {
		if (password == null || minGroups < 1 || minGroups > 4) {
			return false;
		}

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

		int groups = 0;

		if (hasUpper) groups++;
		if (hasLower) groups++;
		if (containsDigit(password)) groups++;
		if (containsSpecialChar(password, "!@#$%^&*()-_+=?")) groups++;

		return groups >= minGroups;
	}

}
