package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PasswordValidatorTest {

    @Test
    void shouldRejectPasswordShorterThanEightCharacters() {
        assertFalse(PasswordValidator.hasMinLength("Abc123", 8));
    }

}
