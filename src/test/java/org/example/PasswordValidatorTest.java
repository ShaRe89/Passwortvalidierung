package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class PasswordValidatorTest {

    @Test
    void shouldRejectPasswordShorterThanEightCharacters() {
        assertFalse(PasswordValidator.hasMinLength("Abc123", 8));
    }

    @Test
    void shouldAcceptPasswordWithExactlyEightCharacters() {
	assertTrue(PasswordValidator.hasMinLength("Abs12345", 8));
    }
	
	@Test
	void shouldDetectDigit() {
		assertTrue(PasswordValidator.containsDigit("Abc123"));
	}

	@Test
	void shouldRejectPasswordWithoutDigit() {
		assertFalse(PasswordValidator.containsDigit("Abcdef"));
	}
	
	@Test
	void shouldAcceptUpperAndLower() {
		assertTrue(PasswordValidator.containsUpperAndLower("Abc"));
	}

	@Test
	void shouldRejectOnlyLowercase() {
		assertFalse(PasswordValidator.containsUpperAndLower("abc"));
	}

	@Test
	void shouldRejectOnlyUppercase() {
		assertFalse(PasswordValidator.containsUpperAndLower("ABC"));
	}
	
	@Test
	void shouldDetectCommonPassword() {
		assertTrue(PasswordValidator.isCommonPassword("Password123"));
	}

	@Test
	void shouldAcceptUnknownPassword() {
		assertFalse(PasswordValidator.isCommonPassword("Xy7k92Lm"));
	}
	
	@Test
	void shouldAcceptValidPassword() {
		assertTrue(PasswordValidator.isValid("Xy7k92Lm"));
	}

	@Test
	void shouldRejectInvalidPasswords() {
		assertFalse(PasswordValidator.isValid("Abc123"));
		assertFalse(PasswordValidator.isValid("Abcdefgh"));
		assertFalse(PasswordValidator.isValid("abcdefgh1"));
		assertFalse(PasswordValidator.isValid("ABCDEFGH1"));
		assertFalse(PasswordValidator.isValid("Password123"));
	}
	
	@Test
	void shouldDetectAllowedSpecialChar() {
		assertTrue(PasswordValidator.containsSpecialChar("Abc123!", "!@#$"));
	}

	@Test
	void shouldRejectMissingSpecialChar() {
		assertFalse(PasswordValidator.containsSpecialChar("Abc123", "!@#$"));
	}

	@Test
	void shouldRejectDisallowedSpecialChar() {
		assertFalse(PasswordValidator.containsSpecialChar("Abc123?", "!@#$"));
	}

	@Test
	void shouldHandleLengthBoundaries() {
		assertFalse(PasswordValidator.hasMinLength("Abc1234", 8));
		assertTrue(PasswordValidator.hasMinLength("Abc12345", 8));
		assertTrue(PasswordValidator.hasMinLength("Abc123456", 8));
		assertFalse(PasswordValidator.hasMinLength("", 8));
	}

	@Test
	void shouldRejectNullPasswordLength() {
		assertFalse(PasswordValidator.hasMinLength(null, 8));
	}

	@Test
	void shouldHandleDigitBoundaries() {
		assertTrue(PasswordValidator.containsDigit("Abc1"));
		assertTrue(PasswordValidator.containsDigit("12345678"));
		assertFalse(PasswordValidator.containsDigit(""));
		assertFalse(PasswordValidator.containsDigit("Abc١"));
	}

	@Test
	void shouldRejectNullInDigitCheck() {
		assertFalse(PasswordValidator.containsDigit(null));
	}

	@Test
	void shouldRejectSingleLetter() {
		assertFalse(PasswordValidator.containsUpperAndLower("A"));
		assertFalse(PasswordValidator.containsUpperAndLower("a"));
	}

	@Test
	void shouldRejectEmptyString() {
		assertFalse(PasswordValidator.containsUpperAndLower(""));
	}

	@Test
	void shouldRejectNullInLetterCheck() {
		assertFalse(PasswordValidator.containsUpperAndLower(null));
	}

	@Test
	void shouldDetectAdditionalCommonPasswords() {
		assertTrue(PasswordValidator.isCommonPassword("Passwort1"));
		assertTrue(PasswordValidator.isCommonPassword("12345678"));
		assertTrue(PasswordValidator.isCommonPassword("Aa345678"));
	}

	@Test
	void shouldNormalizeCommonPasswords() {
		assertTrue(PasswordValidator.isCommonPassword("  PASSWORD123  "));
	}

	@Test
	void shouldRejectNullInCommonPasswordCheck() {
		assertFalse(PasswordValidator.isCommonPassword(null));
	}

	@Test
	void shouldHandleValidationEdgeCases() {
		assertFalse(PasswordValidator.isValid(null));
		assertFalse(PasswordValidator.isValid(""));
		assertFalse(PasswordValidator.isValid("Passwort1"));
		assertFalse(PasswordValidator.isValid("  Passwort1  "));
		assertFalse(PasswordValidator.isValid("12345678"));
		assertTrue(PasswordValidator.isValid("Abc1".repeat(100)));
		assertTrue(PasswordValidator.isValid(" Abc12345 "));
	}

	@Test
	void shouldRejectNullPassword() {
		assertFalse(PasswordValidator.isValid(null));
	}

	@Test
	void shouldRejectEmptyPassword() {
		assertFalse(PasswordValidator.isValid(""));
	}

	@Test
	void shouldRejectNormalizedCommonPassword() {
		assertFalse(PasswordValidator.isValid(" Passwort1 "));
	}

	@Test
	void shouldAcceptVeryLongPassword() {
		assertTrue(PasswordValidator.isValid("Abc123".repeat(100)));
	}

	@Test
	void shouldRejectNullInSpecialCharCheck() {
		assertFalse(PasswordValidator.containsSpecialChar(null, "!@#"));
	}

	@Test
	void shouldRejectNullAllowedCharacters() {
		assertFalse(PasswordValidator.containsSpecialChar("Abc123!", null));
	}

	@Test
	void shouldRejectPasswordWithoutSpecialChar() {
		assertFalse(PasswordValidator.isValidWithSpecialChar("Secure123"));
	}

	@Test
	void shouldAcceptPasswordWithSpecialChar() {
		assertTrue(PasswordValidator.isValidWithSpecialChar("Secure123!"));
	}

	@Test
	void shouldGenerateValidPassword() {
		String password = PasswordValidator.generateSecurePassword(16, "!@#");

		assertEquals(16, password.length());
		assertTrue(PasswordValidator.isValid(password));
		assertTrue(PasswordValidator.containsSpecialChar(password, "!@#"));
	}

	@Test
	void shouldGenerateMinimumLengthPassword() {
		String password = PasswordValidator.generateSecurePassword(8, "!@#");

		assertEquals(8, password.length());
		assertTrue(PasswordValidator.isValid(password));
		assertTrue(PasswordValidator.containsSpecialChar(password, "!@#"));
	}

	@Test
	void shouldRejectInvalidGeneratorLength() {
		assertThrows(IllegalArgumentException.class,
				() -> PasswordValidator.generateSecurePassword(7, "!@#"));
	}

	@Test
	void shouldRejectNullSpecialCharacters() {
		assertThrows(IllegalArgumentException.class,
				() -> PasswordValidator.generateSecurePassword(16, null));
	}

	@Test
	void shouldRejectEmptySpecialCharacters() {
		assertThrows(IllegalArgumentException.class,
				() -> PasswordValidator.generateSecurePassword(16, ""));
	}

	@Test
	void shouldRejectInvalidSpecialCharacters() {
		assertThrows(IllegalArgumentException.class,
				() -> PasswordValidator.generateSecurePassword(16, "abc"));
	}

	@ParameterizedTest
	@ValueSource(strings = {"Abcdef1g", "Secure123", "Xy7k92Lm"})
	void shouldAcceptValidPasswords(String password) {
		assertTrue(PasswordValidator.isValid(password));
	}

	@ParameterizedTest
	@ValueSource(strings = {
			"Abc1def",
			"Abcdefgh",
			"abcdefg1",
			"ABCDEFG1",
			"Passwort1",
			""
	})
	void shouldRejectInvalidPassword(String password) {
		assertFalse(PasswordValidator.isValid(password));
	}

	@Test
	void shouldReturnNoReasonsForValidPassword() {
		ValidationResult result = PasswordValidator.validate("Secure123");

		assertTrue(result.valid());
		assertTrue(result.reasons().isEmpty());
	}

	@Test
	void shouldReturnReasonsForInvalidPassword() {
		ValidationResult result = PasswordValidator.validate("abc");

		assertFalse(result.valid());
		assertEquals(3, result.reasons().size());
	}

	@ParameterizedTest
	@ValueSource(strings = {"Abc123", "Abc!", "abc123!"})
	void shouldAcceptThreeCharacterGroups(String password) {
		assertTrue(PasswordValidator.hasMinCharacterGroups(password, 3));
	}

	@Test
	void shouldRejectTwoCharacterGroups() {
		assertFalse(PasswordValidator.hasMinCharacterGroups("abc123", 3));
	}

	@Test
	void shouldAcceptAllFourCharacterGroups() {
		assertTrue(PasswordValidator.hasMinCharacterGroups("Abc123!", 4));
	}

	@Test
	void shouldRejectNullInCharacterGroups() {
		assertFalse(PasswordValidator.hasMinCharacterGroups(null, 3));
	}

}
