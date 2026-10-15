package com.quiz.gui;

import com.quiz.User;

import javax.swing.*;
import java.awt.*;

public class ResultFrame extends JFrame {

    private User user;
    private int score;
    private int totalQuestions;

    public ResultFrame(
            User user,
            int score,
            int totalQuestions) {

        this.user = user;
        this.score = score;
        this.totalQuestions = totalQuestions;

        setTitle("Quiz Result");

        setSize(500, 450);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setLocationRelativeTo(null);

        setResizable(false);

        createUI();
    }


    // =====================================================
    // CREATE UI
    // =====================================================

    private void createUI() {

        JPanel mainPanel =
                new JPanel(
                        new BorderLayout(15, 15)
                );

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        25, 30, 25, 30
                )
        );


        // =================================================
        // TITLE
        // =================================================

        JLabel titleLabel =
                new JLabel(
                        "QUIZ COMPLETED!",
                        SwingConstants.CENTER
                );

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        28
                )
        );

        titleLabel.setForeground(
                new Color(35, 90, 180)
        );


        // =================================================
        // USER MESSAGE
        // =================================================

        JLabel messageLabel =
                new JLabel(
                        "Well done, "
                                + user.getName()
                                + "!",
                        SwingConstants.CENTER
                );

        messageLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        18
                )
        );


        // =================================================
        // SCORE
        // =================================================

        JLabel scoreLabel =
                new JLabel(
                        "Score: "
                                + score
                                + " / "
                                + totalQuestions,
                        SwingConstants.CENTER
                );

        scoreLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );


        // =================================================
        // PERCENTAGE
        // =================================================

        double percentage =
                ((double) score
                        / totalQuestions)
                        * 100;


        JLabel percentageLabel =
                new JLabel(
                        String.format(
                                "Percentage: %.2f%%",
                                percentage
                        ),
                        SwingConstants.CENTER
                );

        percentageLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        20
                )
        );


        // =================================================
        // RESULT PANEL
        // =================================================

        JPanel resultPanel =
                new JPanel(
                        new GridLayout(
                                4,
                                1,
                                5,
                                5
                        )
                );


        resultPanel.add(
                messageLabel
        );

        resultPanel.add(
                scoreLabel
        );

        resultPanel.add(
                percentageLabel
        );


        String performance;


        if (percentage >= 80) {

            performance =
                    "Excellent performance!";

        } else if (percentage >= 60) {

            performance =
                    "Good job! Keep improving.";

        } else if (percentage >= 40) {

            performance =
                    "Keep practicing!";

        } else {

            performance =
                    "Don't give up. Try again!";
        }


        JLabel performanceLabel =
                new JLabel(
                        performance,
                        SwingConstants.CENTER
                );

        performanceLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        16
                )
        );


        resultPanel.add(
                performanceLabel
        );


        // =================================================
        // BUTTONS
        // =================================================

        JButton historyButton =
                new JButton(
                        "VIEW RESULT HISTORY"
                );

        historyButton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );


        JButton exitButton =
                new JButton(
                        "EXIT"
                );

        exitButton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );


        JPanel buttonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.CENTER,
                                15,
                                5
                        )
                );


        buttonPanel.add(
                historyButton
        );

        buttonPanel.add(
                exitButton
        );


        // =================================================
        // BUTTON ACTIONS
        // =================================================

        historyButton.addActionListener(
                e -> {

                    ResultHistoryFrame historyFrame =
                            new ResultHistoryFrame(
                                    user
                            );

                    historyFrame.setVisible(true);
                }
        );


        exitButton.addActionListener(
                e -> System.exit(0)
        );


        // =================================================
        // ADD COMPONENTS
        // =================================================

        mainPanel.add(
                titleLabel,
                BorderLayout.NORTH
        );

        mainPanel.add(
                resultPanel,
                BorderLayout.CENTER
        );

        mainPanel.add(
                buttonPanel,
                BorderLayout.SOUTH
        );


        add(mainPanel);
    }


    // =====================================================
    // MAIN
    // =====================================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                () -> {

                    User testUser =
                            new User(
                                    1,
                                    "Test User",
                                    "test@gmail.com",
                                    "1234"
                            );

                    ResultFrame frame =
                            new ResultFrame(
                                    testUser,
                                    4,
                                    5
                            );

                    frame.setVisible(true);
                }
        );
    }
}