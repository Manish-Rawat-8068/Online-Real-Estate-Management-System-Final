package com.manishrawat.realestate;

import com.manishrawat.realestate.service.AuthService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;

class AuthServiceTest {
    private final AuthService auth = new AuthService();

    @Test
    void rejectsIncompleteAndInvalidRegistrationWithoutDatabaseAccess() throws Exception {
        assertFalse(auth.register("", "user@example.com", "password123", "123"));
        assertFalse(auth.register("Tenant", "not-an-email", "password123", "123"));
        assertFalse(auth.register("Tenant", "user@example.com", "short", "123"));
        assertFalse(auth.register("Tenant", "user@example.com", "password123", "x".repeat(31)));
    }

    @Test
    void rejectsMissingLoginFieldsWithoutDatabaseAccess() throws Exception {
        assertNull(auth.login(null, "password"));
        assertNull(auth.login("user@example.com", null));
    }
}
