package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PasswordValidatorTest {

    @Test
    void shouldRejectPasswordShorterThanEightCharacters() {
        assertFalse(PasswordValidator.hasMinLength("Abc123", 8));
    }

    @Test
    void shouldAcceptPasswordWithExactlyEightCharacters() {
        assertTrue(PasswordValidator.hasMinLength("Abc12345", 8));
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

}
