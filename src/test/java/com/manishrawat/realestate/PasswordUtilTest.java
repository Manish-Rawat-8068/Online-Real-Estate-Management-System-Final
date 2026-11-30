package com.manishrawat.realestate;

import com.manishrawat.realestate.util.PasswordUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PasswordUtilTest {
    @Test
    void hashesAndMatchesTheOriginalPassword() {
        String hash = PasswordUtil.hash("review-demo-123");

        assertTrue(PasswordUtil.isBcryptHash(hash));
        assertTrue(PasswordUtil.matches("review-demo-123", hash));
        assertFalse(PasswordUtil.matches("incorrect-password", hash));
    }

    @Test
    void rejectsPlainTextAndMalformedStoredValues() {
        assertFalse(PasswordUtil.isBcryptHash("plain-text"));
        assertFalse(PasswordUtil.matches("plain-text", "plain-text"));
        assertFalse(PasswordUtil.matches("password", "$2a$12$not-a-valid-bcrypt-value"));
    }

    @Test
    void rejectsMissingPasswords() {
        assertThrows(IllegalArgumentException.class, () -> PasswordUtil.hash(" "));
        assertThrows(IllegalArgumentException.class, () -> PasswordUtil.hash("é".repeat(37)));
        assertFalse(PasswordUtil.matches(null, null));
        assertFalse(PasswordUtil.matches("password", null));
    }
}
