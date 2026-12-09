
package com.quiz.gui;

import com.quiz.DatabaseConnection;
import com.quiz.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class QuestionManagementFrame extends JFrame {

    private JTable table;
    private DefaultTableModel model;
    private final User user;

    public QuestionManagementFrame() {
        this(null);
    }

    public QuestionManagementFrame(User user) {
        this.user = user;

        setTitle("Question Management");
        setSize(900, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        model = new DefaultTableModel(
            new String[]{"ID", "Question", "Option A", "Option B",
                         "Option C", "Option D", "Correct Answer"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel panel = new JPanel();

        JButton addButton = new JButton("Add Question");
        JButton editButton = new JButton("Edit Question");
        JButton deleteButton = new JButton("Delete Question");
        JButton refreshButton = new JButton("Refresh");
        JButton leaderboardButton = new JButton("Leaderboard");

        panel.add(addButton);
        panel.add(editButton);
        panel.add(deleteButton);
        panel.add(refreshButton);
        panel.add(leaderboardButton);

        add(panel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addQuestion());
        editButton.addActionListener(e -> editQuestion());
        deleteButton.addActionListener(e -> deleteQuestion());
        refreshButton.addActionListener(e -> loadQuestions());

        leaderboardButton.addActionListener(e -> {
            LeaderboardFrame frame = new LeaderboardFrame(user);

            if (frame.isAccessGranted()) {
                frame.setLocationRelativeTo(this);
                frame.setVisible(true);
            }
        });

        loadQuestions();
    }

    private void loadQuestions() {
        model.setRowCount(0);

        String sql = "SELECT * FROM questions";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("question_text"),
                    rs.getString("option_a"),
                    rs.getString("option_b"),
                    rs.getString("option_c"),
                    rs.getString("option_d"),
                    rs.getString("correct_answer")
                });
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Could not load questions: " + e.getMessage());
        }
    }

    private void addQuestion() {
        JTextField question = new JTextField();
        JTextField a = new JTextField();
        JTextField b = new JTextField();
        JTextField c = new JTextField();
        JTextField d = new JTextField();
        JTextField answer = new JTextField();

        Object[] fields = {
            "Question:", question,
            "Option A:", a,
            "Option B:", b,
            "Option C:", c,
            "Option D:", d,
            "Correct Answer (A/B/C/D):", answer
        };

        int result = JOptionPane.showConfirmDialog(
            this, fields, "Add Question",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) return;

        String correct = answer.getText().trim().toUpperCase();

        if (question.getText().trim().isEmpty()
                || a.getText().trim().isEmpty()
                || b.getText().trim().isEmpty()
                || c.getText().trim().isEmpty()
                || d.getText().trim().isEmpty()
                || !correct.matches("[ABCD]")) {
            JOptionPane.showMessageDialog(this,
                "Fill every field and enter A, B, C, or D as the answer.");
            return;
        }

        String sql = "INSERT INTO questions "
            + "(question_text, option_a, option_b, option_c, option_d, correct_answer) "
            + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, question.getText().trim());
            ps.setString(2, a.getText().trim());
            ps.setString(3, b.getText().trim());
            ps.setString(4, c.getText().trim());
            ps.setString(5, d.getText().trim());
            ps.setString(6, correct);

            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Question added successfully!");
            loadQuestions();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Could not add question: " + e.getMessage());
        }
    }

    private void editQuestion() {
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a question to edit.");
            return;
        }

        int id = (int) model.getValueAt(row, 0);

        JTextField question = new JTextField(model.getValueAt(row, 1).toString());
        JTextField a = new JTextField(model.getValueAt(row, 2).toString());
        JTextField b = new JTextField(model.getValueAt(row, 3).toString());
        JTextField c = new JTextField(model.getValueAt(row, 4).toString());
        JTextField d = new JTextField(model.getValueAt(row, 5).toString());
        JTextField answer = new JTextField(model.getValueAt(row, 6).toString());

        Object[] fields = {
            "Question:", question,
            "Option A:", a,
            "Option B:", b,
            "Option C:", c,
            "Option D:", d,
            "Correct Answer (A/B/C/D):", answer
        };

        int result = JOptionPane.showConfirmDialog(
            this, fields, "Edit Question",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) return;

        String correct = answer.getText().trim().toUpperCase();

        if (question.getText().trim().isEmpty()
                || a.getText().trim().isEmpty()
                || b.getText().trim().isEmpty()
                || c.getText().trim().isEmpty()
                || d.getText().trim().isEmpty()
                || !correct.matches("[ABCD]")) {
            JOptionPane.showMessageDialog(this,
                "Fill every field and enter A, B, C, or D as the answer.");
            return;
        }

        String sql = "UPDATE questions SET question_text=?, option_a=?, "
            + "option_b=?, option_c=?, option_d=?, correct_answer=? WHERE id=?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, question.getText().trim());
            ps.setString(2, a.getText().trim());
            ps.setString(3, b.getText().trim());
            ps.setString(4, c.getText().trim());
            ps.setString(5, d.getText().trim());
            ps.setString(6, correct);
            ps.setInt(7, id);

            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Question updated successfully!");
            loadQuestions();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Could not update question: " + e.getMessage());
        }
    }

    private void deleteQuestion() {
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a question to delete.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
            this, "Are you sure you want to delete this question?",
            "Confirm Delete", JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        int id = (int) model.getValueAt(row, 0);

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "DELETE FROM questions WHERE id = ?")) {

            ps.setInt(1, id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Question deleted successfully!");
            loadQuestions();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Could not delete question: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new QuestionManagementFrame().setVisible(true);
        });
    }
}
