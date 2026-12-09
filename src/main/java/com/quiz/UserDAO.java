
package com.quiz;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class UserDAO {

    public boolean registerUser(User user) {
        String sql = "INSERT INTO users (name, email, password, role) VALUES (?, ?, ?, 'STUDENT')";

        try (Connection connection = DatabaseConnection.getConnection()) {
            if (connection == null) {
                return false;
            }

            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, user.getName());
                statement.setString(2, user.getEmail());
                statement.setString(3, user.getPassword());
                return statement.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<User> getAllUsers() throws SQLException {
        List<User> users = new ArrayList<>();
        String sql = "SELECT id, name, email, role FROM users ORDER BY id";

        try (Connection connection = DatabaseConnection.getConnection()) {
            if (connection == null) {
                throw new SQLException("Could not connect to the database.");
            }

            try (PreparedStatement statement = connection.prepareStatement(sql);
                 ResultSet result = statement.executeQuery()) {

                while (result.next()) {
                    users.add(new User(
                            result.getInt("id"),
                            result.getString("name"),
                            result.getString("email"),
                            "",
                            result.getString("role")
                    ));
                }
            }
        }
        return users;
    }

    public Map<String, Integer> getUserCounts() throws SQLException {
        Map<String, Integer> counts = new LinkedHashMap<>();

        String sql = "SELECT UPPER(role) AS user_role, COUNT(*) AS total FROM users GROUP BY UPPER(role)";

        counts.put("STUDENT", 0);
        counts.put("TEACHER", 0);
        counts.put("ADMIN", 0);

        try (Connection connection = DatabaseConnection.getConnection()) {
            if (connection == null) {
                throw new SQLException("Could not connect to the database.");
            }

            try (PreparedStatement statement = connection.prepareStatement(sql);
                 ResultSet result = statement.executeQuery()) {

                while (result.next()) {
                    String role = result.getString("user_role");

                    if (counts.containsKey(role)) {
                        counts.put(role, result.getInt("total"));
                    }
                }
            }
        }
        return counts;
    }

    public void updateUserRole(int userId, String newRole, int currentAdminId) throws SQLException {
        if (!newRole.matches("STUDENT|TEACHER|ADMIN")) {
            throw new SQLException("Select a valid user role.");
        }

        if (userId == currentAdminId && !"ADMIN".equals(newRole)) {
            throw new SQLException("You cannot remove the Admin role from your own account.");
        }

        String currentRoleSql = "SELECT role FROM users WHERE id = ? FOR UPDATE";
        String countAdminsSql = "SELECT COUNT(*) FROM users WHERE UPPER(role) = 'ADMIN'";
        String updateSql = "UPDATE users SET role = ? WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection()) {
            if (connection == null) {
                throw new SQLException("Could not connect to the database.");
            }

            connection.setAutoCommit(false);

            try {
                String currentRole;

                try (PreparedStatement statement = connection.prepareStatement(currentRoleSql)) {
                    statement.setInt(1, userId);

                    try (ResultSet result = statement.executeQuery()) {
                        if (!result.next()) {
                            throw new SQLException("User not found.");
                        }
                        currentRole = result.getString("role");
                    }
                }

                if ("ADMIN".equalsIgnoreCase(currentRole) && !"ADMIN".equals(newRole)) {
                    try (PreparedStatement statement = connection.prepareStatement(countAdminsSql);
                         ResultSet result = statement.executeQuery()) {

                        result.next();

                        if (result.getInt(1) <= 1) {
                            throw new SQLException("The platform must have at least one Admin account.");
                        }
                    }
                }

                try (PreparedStatement statement = connection.prepareStatement(updateSql)) {
                    statement.setString(1, newRole);
                    statement.setInt(2, userId);

                    if (statement.executeUpdate() == 0) {
                        throw new SQLException("No user was updated.");
                    }
                }

                connection.commit();

            } catch (SQLException e) {
                connection.rollback();
                throw e;
            } finally {
                connection.setAutoCommit(true);
            }
        }
    }

    public void deleteUser(int userId, int currentAdminId) throws SQLException {
        if (userId == currentAdminId) {
            throw new SQLException("You cannot delete the account you are currently using.");
        }

        String roleSql = "SELECT role FROM users WHERE id = ? FOR UPDATE";
        String countAdminsSql = "SELECT COUNT(*) FROM users WHERE UPPER(role) = 'ADMIN'";
        String deleteSql = "DELETE FROM users WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection()) {
            if (connection == null) {
                throw new SQLException("Could not connect to the database.");
            }

            connection.setAutoCommit(false);

            try {
                String role;

                try (PreparedStatement statement = connection.prepareStatement(roleSql)) {
                    statement.setInt(1, userId);

                    try (ResultSet result = statement.executeQuery()) {
                        if (!result.next()) {
                            throw new SQLException("User not found.");
                        }
                        role = result.getString("role");
                    }
                }

                if ("ADMIN".equalsIgnoreCase(role)) {
                    try (PreparedStatement statement = connection.prepareStatement(countAdminsSql);
                         ResultSet result = statement.executeQuery()) {

                        result.next();

                        if (result.getInt(1) <= 1) {
                            throw new SQLException("You cannot delete the last Admin account.");
                        }
                    }
                }

                try (PreparedStatement statement = connection.prepareStatement(deleteSql)) {
                    statement.setInt(1, userId);

                    if (statement.executeUpdate() == 0) {
                        throw new SQLException("No user was deleted.");
                    }
                }

                connection.commit();

            } catch (SQLException e) {
                connection.rollback();
                throw e;
            } finally {
                connection.setAutoCommit(true);
            }
        }
    }
}
