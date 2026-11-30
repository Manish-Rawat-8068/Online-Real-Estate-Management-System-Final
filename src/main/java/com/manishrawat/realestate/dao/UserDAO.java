package com.manishrawat.realestate.dao;

import com.manishrawat.realestate.model.Admin;
import com.manishrawat.realestate.model.Manager;
import com.manishrawat.realestate.model.Tenant;
import com.manishrawat.realestate.model.User;
import com.manishrawat.realestate.util.DBConnection;
import com.manishrawat.realestate.util.PasswordUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** JDBC persistence for user accounts. Password values are never returned in model objects. */
public class UserDAO implements GenericRepository<User> {
    public User login(String email, String password) throws Exception {
        if (email == null || email.isBlank() || password == null || password.isEmpty()) {
            return null;
        }

        String query = "SELECT * FROM users WHERE email = ?";
        try (Connection connection = DBConnection.getConnection()) {
            User user;
            String storedPassword;
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setString(1, email.trim());
                try (ResultSet result = statement.executeQuery()) {
                    if (!result.next()) {
                        return null;
                    }
                    storedPassword = result.getString("password");
                    boolean hashedPassword = PasswordUtil.isBcryptHash(storedPassword);
                    boolean valid = hashedPassword
                            ? PasswordUtil.matches(password, storedPassword)
                            : Objects.equals(password, storedPassword);
                    if (!valid) {
                        return null;
                    }
                    user = map(result);
                }
            }

            // Existing schema seed accounts use plain values; upgrade them after a valid login.
            if (!PasswordUtil.isBcryptHash(storedPassword)) {
                upgradeLegacyPassword(connection, email.trim(), storedPassword, PasswordUtil.hash(password));
            }
            return user;
        }
    }

    private void upgradeLegacyPassword(Connection connection, String email, String oldValue, String newHash)
            throws Exception {
        String query = "UPDATE users SET password = ? WHERE email = ? AND password = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, newHash);
            statement.setString(2, email);
            statement.setString(3, oldValue);
            statement.executeUpdate();
        }
    }

    public boolean register(String name, String email, String password, String phone) throws Exception {
        String query = "INSERT INTO users(name, email, password, role, phone) VALUES(?, ?, ?, ?, ?)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, name.trim());
            statement.setString(2, email.trim());
            statement.setString(3, PasswordUtil.hash(password));
            statement.setString(4, "TENANT");
            statement.setString(5, phone == null ? "" : phone.trim());
            return statement.executeUpdate() > 0;
        }
    }

    public boolean updateProfile(int userId, String name, String phone) throws Exception {
        String query = "UPDATE users SET name = ?, phone = ? WHERE id = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, name.trim());
            statement.setString(2, phone == null ? "" : phone.trim());
            statement.setInt(3, userId);
            return statement.executeUpdate() > 0;
        }
    }

    @Override
    public List<User> findAll() throws Exception {
        List<User> users = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement("SELECT * FROM users ORDER BY id DESC");
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                users.add(map(result));
            }
        }
        return users;
    }

    @Override
    public User findById(int id) throws Exception {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement("SELECT * FROM users WHERE id = ?")) {
            statement.setInt(1, id);
            try (ResultSet result = statement.executeQuery()) {
                return result.next() ? map(result) : null;
            }
        }
    }

    public int count() throws Exception {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement("SELECT COUNT(*) FROM users");
             ResultSet result = statement.executeQuery()) {
            result.next();
            return result.getInt(1);
        }
    }

    private User map(ResultSet result) throws Exception {
        int id = result.getInt("id");
        String name = result.getString("name");
        String email = result.getString("email");
        String role = result.getString("role");
        String phone = result.getString("phone");

        return switch (role) {
            case "ADMIN" -> new Admin(id, name, email, null, phone);
            case "MANAGER" -> new Manager(id, name, email, null, phone);
            default -> new Tenant(id, name, email, null, phone);
        };
    }
}
