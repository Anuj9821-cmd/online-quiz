package com.quiz;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ResultDAO {

    // =====================================================
    // SAVE RESULT
    // =====================================================

    public boolean saveResult(
            int userId,
            int score,
            int totalQuestions) {

        String sql =
                "INSERT INTO results " +
                "(user_id, score, total_questions) " +
                "VALUES (?, ?, ?)";

        try (
                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(1, userId);
            statement.setInt(2, score);
            statement.setInt(3, totalQuestions);

            int rows =
                    statement.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Could not save result!"
            );

            e.printStackTrace();

            return false;
        }
    }


    // =====================================================
    // GET RESULT HISTORY
    // =====================================================

    public ResultSet getResultHistory(int userId) {

        String sql =
                "SELECT id, score, total_questions, quiz_date " +
                "FROM results " +
                "WHERE user_id = ? " +
                "ORDER BY quiz_date DESC";

        try {

            Connection connection =
                    DatabaseConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setInt(1, userId);

            return statement.executeQuery();

        } catch (SQLException e) {

            System.out.println(
                    "Could not load result history!"
            );

            e.printStackTrace();

            return null;
        }
    }
}