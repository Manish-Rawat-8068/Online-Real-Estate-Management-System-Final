package com.manishrawat.realestate.util;

import org.mindrot.jbcrypt.BCrypt;

import java.nio.charset.StandardCharsets;

/** Hashes passwords with BCrypt and verifies stored BCrypt hashes. */
public final class PasswordUtil {
    private static final String BCRYPT_PATTERN = "^\\$2[aby]\\$\\d{2}\\$[./A-Za-z0-9]{53}$";
    private static final int WORK_FACTOR = 12;

    private PasswordUtil() {
    }

    public static String hash(String password) {
        if (password == null || password.isBlank()
                || password.getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new IllegalArgumentException("Password must contain 1 to 72 UTF-8 bytes.");
        }
        return BCrypt.hashpw(password, BCrypt.gensalt(WORK_FACTOR));
    }

    public static boolean isBcryptHash(String value) {
        return value != null && value.matches(BCRYPT_PATTERN);
    }

    public static boolean matches(String password, String storedHash) {
        if (password == null || !isBcryptHash(storedHash)) {
            return false;
        }
        try {
            return BCrypt.checkpw(password, storedHash);
        } catch (IllegalArgumentException ex) {
            return false;
        }
    }
}
