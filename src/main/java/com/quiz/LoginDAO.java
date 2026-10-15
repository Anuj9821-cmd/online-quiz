
package com.quiz;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginDAO {

    public User login(String email, String password) {

        String sql = "SELECT id, name, email, password, role FROM users WHERE email = ? AND password = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, email);
            statement.setString(2, password);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    User user = new User(
                            result.getInt("id"),
                            result.getString("name"),
                            result.getString("email"),
                            result.getString("password"),
                            result.getString("role")
                    );

                    System.out.println("Login successful!");
                    System.out.println("User role: " + user.getRole());

                    return user;
                }
            }

            System.out.println("Invalid email or password!");
            return null;

        } catch (SQLException e) {

            System.out.println("Login failed!");
            e.printStackTrace();

            return null;
        }
    }

    public boolean register(String name, String email, String password) {

        String sql =
                "INSERT INTO users (name, email, password) VALUES (?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, name);
            statement.setString(2, email);
            statement.setString(3, password);

            int rowsInserted = statement.executeUpdate();

            if (rowsInserted > 0) {
                System.out.println("User registered successfully!");
                return true;
            }

        } catch (SQLException e) {

            if (e.getErrorCode() == 1062) {
                System.out.println("Email already exists!");
            } else {
                System.out.println("Registration failed!");
                e.printStackTrace();
            }
        }

        return false;
    }
}