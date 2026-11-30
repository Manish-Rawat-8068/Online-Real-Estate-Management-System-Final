package com.manishrawat.realestate.dao;

import com.manishrawat.realestate.model.Application;
import com.manishrawat.realestate.model.User;
import com.manishrawat.realestate.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/** Reads and updates rental applications using parameterized JDBC queries. */
public class ApplicationDAO {
    private static final String APPLICATION_COLUMNS =
            "SELECT a.*, p.title AS property_title, u.name AS tenant_name "
                    + "FROM rental_applications a "
                    + "JOIN properties p ON a.property_id = p.id "
                    + "JOIN users u ON a.tenant_id = u.id ";

    public boolean apply(int propertyId, int tenantId, String message) throws Exception {
        String query = "INSERT INTO rental_applications(property_id, tenant_id, message) "
                + "SELECT p.id, ?, ? FROM properties p WHERE p.id = ? AND p.status = 'APPROVED' "
                + "AND NOT EXISTS (SELECT 1 FROM rental_applications a WHERE a.property_id = p.id AND a.tenant_id = ?)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, tenantId);
            statement.setString(2, message);
            statement.setInt(3, propertyId);
            statement.setInt(4, tenantId);
            return statement.executeUpdate() > 0;
        }
    }

    public List<Application> forTenant(int tenantId) throws Exception {
        return list(APPLICATION_COLUMNS + "WHERE a.tenant_id = ? ORDER BY a.id DESC", tenantId);
    }

    public List<Application> all() throws Exception {
        return list(APPLICATION_COLUMNS + "ORDER BY a.id DESC");
    }

    public List<Application> forManager(int managerId) throws Exception {
        return list(APPLICATION_COLUMNS + "WHERE p.manager_id = ? ORDER BY a.id DESC", managerId);
    }

    public List<Application> approvedWithoutAgreement(int managerId) throws Exception {
        String query = APPLICATION_COLUMNS
                + "LEFT JOIN rental_agreements g ON g.application_id = a.id "
                + "WHERE a.status = 'APPROVED' AND g.id IS NULL "
                + "AND (? = -1 OR p.manager_id = ?) ORDER BY a.id DESC";
        return list(query, managerId, managerId);
    }

    public int updateStatus(int applicationId, String status, User actor) throws Exception {
        if (status == null || !List.of("PENDING", "APPROVED", "REJECTED").contains(status)
                || !("ADMIN".equals(actor.getRole()) || "MANAGER".equals(actor.getRole()))) {
            throw new IllegalArgumentException("The account cannot set this application status.");
        }
        String query = "UPDATE rental_applications a JOIN properties p ON p.id = a.property_id "
                + "SET a.status = ? WHERE a.id = ? AND (? = 'ADMIN' OR p.manager_id = ?)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, status);
            statement.setInt(2, applicationId);
            statement.setString(3, actor.getRole());
            statement.setInt(4, actor.getId());
            if (statement.executeUpdate() == 0) {
                throw new IllegalArgumentException("Application not found or access denied.");
            }
        }
        String tenantQuery = "SELECT tenant_id FROM rental_applications WHERE id = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(tenantQuery)) {
            statement.setInt(1, applicationId);
            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) {
                    throw new IllegalArgumentException("Application not found.");
                }
                return result.getInt(1);
            }
        }
    }

    private List<Application> list(String query, int... parameters) throws Exception {
        List<Application> applications = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            for (int i = 0; i < parameters.length; i++) {
                statement.setInt(i + 1, parameters[i]);
            }
            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    Application application = new Application();
                    application.id = result.getInt("id");
                    application.propertyId = result.getInt("property_id");
                    application.tenantId = result.getInt("tenant_id");
                    application.status = result.getString("status");
                    application.message = result.getString("message");
                    application.propertyTitle = result.getString("property_title");
                    application.tenantName = result.getString("tenant_name");
                    applications.add(application);
                }
            }
        }
        return applications;
    }

}
