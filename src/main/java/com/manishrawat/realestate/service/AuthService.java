package com.manishrawat.realestate.service;

import com.manishrawat.realestate.dao.UserDAO;
import com.manishrawat.realestate.model.User;

import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;

/** Validates account input before delegating persistence to UserDAO. */
public class AuthService {
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");
    private final UserDAO dao = new UserDAO();

    public User login(String email, String password) throws Exception {
        if (email == null || password == null) {
            return null;
        }
        return dao.login(email.trim(), password);
    }

    public boolean register(String name, String email, String password, String phone) throws Exception {
        if (name == null || name.isBlank() || name.length() > 100
                || email == null || email.length() > 120 || !EMAIL_PATTERN.matcher(email.trim()).matches()
                || password == null || password.length() < 8
                || password.getBytes(StandardCharsets.UTF_8).length > 72
                || (phone != null && phone.length() > 30)) {
            return false;
        }
        return dao.register(name.trim(), email.trim(), password, phone);
    }
}
