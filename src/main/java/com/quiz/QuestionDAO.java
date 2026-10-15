package com.quiz;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class QuestionDAO {

    public List<Question> getAllQuestions() {

        List<Question> questions = new ArrayList<>();

        String sql = "SELECT id, question_text, option_a, option_b, option_c, option_d, correct_answer FROM questions";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {

                Question question = new Question(
                        result.getInt("id"),
                        result.getString("question_text"),
                        result.getString("option_a"),
                        result.getString("option_b"),
                        result.getString("option_c"),
                        result.getString("option_d"),
                        result.getString("correct_answer").charAt(0)
                );

                questions.add(question);
            }

        } catch (SQLException e) {
            System.out.println("Could not load questions!");
            e.printStackTrace();
        }

        return questions;
    }
}