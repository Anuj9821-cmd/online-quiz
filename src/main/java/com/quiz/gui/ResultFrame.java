
package com.quiz.gui;

import com.quiz.User;

import javax.swing.*;
import java.awt.*;

public class ResultFrame extends JFrame {

    private User user;
    private int score;
    private int totalQuestions;

    public ResultFrame(User user, int score, int totalQuestions) {

        this.user = user;
        this.score = score;
        this.totalQuestions = totalQuestions;

        setTitle("Quiz Result");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        createUI();
    }

    private void createUI() {

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(25, 30, 25, 30)
        );

        JLabel titleLabel = new JLabel(
                "QUIZ COMPLETED!",
                SwingConstants.CENTER
        );

        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(new Color(35, 90, 180));

        JLabel messageLabel = new JLabel(
                "Well done, " + user.getName() + "!",
                SwingConstants.CENTER
        );

        messageLabel.setFont(new Font("Arial", Font.PLAIN, 18));

        JLabel scoreLabel = new JLabel(
                "Score: " + score + " / " + totalQuestions,
                SwingConstants.CENTER
        );

        scoreLabel.setFont(new Font("Arial", Font.BOLD, 24));

        double percentage = totalQuestions > 0
                ? ((double) score / totalQuestions) * 100
                : 0;

        JLabel percentageLabel = new JLabel(
                String.format("Percentage: %.2f%%", percentage),
                SwingConstants.CENTER
        );

        percentageLabel.setFont(new Font("Arial", Font.BOLD, 20));

        String performance;

        if (percentage >= 80) {
            performance = "Excellent performance!";
        } else if (percentage >= 60) {
            performance = "Good job! Keep improving.";
        } else if (percentage >= 40) {
            performance = "Keep practicing!";
        } else {
            performance = "Don't give up. Try again!";
        }

        JLabel performanceLabel = new JLabel(
                performance,
                SwingConstants.CENTER
        );

        performanceLabel.setFont(
                new Font("Arial", Font.PLAIN, 16)
        );

        JPanel resultPanel = new JPanel(
                new GridLayout(4, 1, 5, 5)
        );

        resultPanel.add(messageLabel);
        resultPanel.add(scoreLabel);
        resultPanel.add(percentageLabel);
        resultPanel.add(performanceLabel);

        JButton historyButton = new JButton("RESULT HISTORY");
        JButton leaderboardButton = new JButton("VIEW LEADERBOARD");
        JButton exitButton = new JButton("EXIT");

        historyButton.setFont(new Font("Arial", Font.BOLD, 13));
        leaderboardButton.setFont(new Font("Arial", Font.BOLD, 13));
        exitButton.setFont(new Font("Arial", Font.BOLD, 13));

        leaderboardButton.setBackground(new Color(35, 150, 110));
        leaderboardButton.setForeground(Color.WHITE);
        leaderboardButton.setFocusPainted(false);

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 10, 5)
        );

        buttonPanel.add(historyButton);
        buttonPanel.add(leaderboardButton);
        buttonPanel.add(exitButton);

        historyButton.addActionListener(e -> {

            ResultHistoryFrame historyFrame =
                    new ResultHistoryFrame(user);

            historyFrame.setVisible(true);
        });

        leaderboardButton.addActionListener(e -> {

            LeaderboardFrame leaderboardFrame =
                    new LeaderboardFrame(user);

            if (leaderboardFrame.isAccessGranted()) {
                leaderboardFrame.setVisible(true);
            }
        });

        exitButton.addActionListener(e -> System.exit(0));

        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(resultPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            User testUser = new User(
                    1,
                    "Test User",
                    "test@gmail.com",
                    "1234"
            );

            ResultFrame frame = new ResultFrame(
                    testUser,
                    4,
                    5
            );

            frame.setVisible(true);
        });
    }
}
