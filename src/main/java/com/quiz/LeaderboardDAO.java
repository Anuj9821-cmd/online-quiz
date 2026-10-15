
package com.quiz;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;

public class LeaderboardDAO {

    public DefaultTableModel getLeaderboard() {
        String[] columns = {
            "Rank",
            "Student Name",
            "Best Percentage",
            "Total Attempts"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        String sql =
            "SELECT u.name, " +
            "MAX(r.score * 100.0 / NULLIF(r.total_questions, 0)) AS best_percentage, " +
            "COUNT(r.id) AS attempts " +
            "FROM users u " +
            "JOIN results r ON u.id = r.user_id " +
            "WHERE u.role = 'STUDENT' " +
            "GROUP BY u.id, u.name " +
            "ORDER BY best_percentage DESC, attempts DESC, u.name ASC";

        try (Connection con = DatabaseConnection.getConnection()) {
            if (con == null) {
                throw new IllegalStateException(
                    "Database connection is null."
                );
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                int rank = 1;

                while (rs.next()) {
                    double percentage = rs.getDouble("best_percentage");
                    String formattedPercentage =
                        rs.wasNull() ? "N/A"
                        : String.format("%.2f%%", percentage);

                    model.addRow(new Object[]{
                        rank++,
                        rs.getString("name"),
                        formattedPercentage,
                        rs.getInt("attempts")
                    });
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(
                "Unable to load leaderboard: " + e.getMessage(), e
            );
        }

        return model;
    }
}
