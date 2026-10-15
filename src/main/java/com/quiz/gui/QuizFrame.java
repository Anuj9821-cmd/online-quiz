
package com.quiz.gui;

import com.quiz.Question;
import com.quiz.QuestionDAO;
import com.quiz.ResultDAO;
import com.quiz.User;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class QuizFrame extends JFrame {

    private User user;
    private List<Question> questions;

    private int currentQuestion = 0;
    private int score = 0;

    // 30-minute total exam timer
    private int timeRemaining = 30 * 60;
    private Timer examTimer;

    private JLabel questionLabel;
    private JLabel questionNumberLabel;
    private JLabel timerLabel;

    private JRadioButton optionA;
    private JRadioButton optionB;
    private JRadioButton optionC;
    private JRadioButton optionD;

    private JButton nextButton;

    private ButtonGroup optionGroup;

    public QuizFrame(User user) {

        this.user = user;

        // Load questions from database
        QuestionDAO questionDAO = new QuestionDAO();
        questions = questionDAO.getAllQuestions();

        // Window settings
        setTitle("Online Quiz - " + user.getName());
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main panel
        JPanel mainPanel = new JPanel(
                new BorderLayout(15, 15)
        );

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        20, 25, 20, 25
                )
        );

        // =========================
        // TOP PANEL
        // =========================

        JPanel topPanel = new JPanel(
                new BorderLayout()
        );

        questionNumberLabel = new JLabel();

        questionNumberLabel.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        timerLabel = new JLabel();

        timerLabel.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        topPanel.add(
                questionNumberLabel,
                BorderLayout.WEST
        );

        topPanel.add(
                timerLabel,
                BorderLayout.EAST
        );

        // =========================
        // QUESTION PANEL
        // =========================

        JPanel questionPanel = new JPanel(
                new BorderLayout()
        );

        questionPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        10, 5, 10, 5
                )
        );

        questionLabel = new JLabel();

        questionLabel.setFont(
                new Font("Arial", Font.BOLD, 19)
        );

        questionPanel.add(
                questionLabel,
                BorderLayout.CENTER
        );

        // =========================
        // OPTIONS PANEL
        // =========================

        JPanel optionsPanel = new JPanel(
                new GridLayout(4, 1, 10, 10)
        );

        optionA = new JRadioButton();
        optionB = new JRadioButton();
        optionC = new JRadioButton();
        optionD = new JRadioButton();

        Font optionFont = new Font(
                "Arial",
                Font.PLAIN,
                16
        );

        optionA.setFont(optionFont);
        optionB.setFont(optionFont);
        optionC.setFont(optionFont);
        optionD.setFont(optionFont);

        optionGroup = new ButtonGroup();

        optionGroup.add(optionA);
        optionGroup.add(optionB);
        optionGroup.add(optionC);
        optionGroup.add(optionD);

        optionsPanel.add(optionA);
        optionsPanel.add(optionB);
        optionsPanel.add(optionC);
        optionsPanel.add(optionD);

        // =========================
        // CENTER PANEL
        // =========================

        JPanel centerPanel = new JPanel(
                new BorderLayout(10, 10)
        );

        centerPanel.add(
                questionPanel,
                BorderLayout.NORTH
        );

        centerPanel.add(
                optionsPanel,
                BorderLayout.CENTER
        );

        // =========================
        // BOTTOM PANEL
        // =========================

        JPanel bottomPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        nextButton = new JButton("NEXT");

        nextButton.setFont(
                new Font("Arial", Font.BOLD, 15)
        );

        nextButton.setPreferredSize(
                new Dimension(120, 40)
        );

        bottomPanel.add(nextButton);

        // =========================
        // ADD PANELS
        // =========================

        mainPanel.add(
                topPanel,
                BorderLayout.NORTH
        );

        mainPanel.add(
                centerPanel,
                BorderLayout.CENTER
        );

        mainPanel.add(
                bottomPanel,
                BorderLayout.SOUTH
        );

        add(mainPanel);

        // =========================
        // NEXT BUTTON
        // =========================

        nextButton.addActionListener(
                e -> nextQuestion()
        );

        // =========================
        // CLOSE WINDOW
        // =========================

        addWindowListener(
                new java.awt.event.WindowAdapter() {

                    @Override
                    public void windowClosing(
                            java.awt.event.WindowEvent e
                    ) {

                        int choice =
                                JOptionPane.showConfirmDialog(
                                        QuizFrame.this,
                                        "Are you sure you want to exit the quiz?",
                                        "Exit Quiz",
                                        JOptionPane.YES_NO_OPTION
                                );

                        if (choice ==
                                JOptionPane.YES_OPTION) {

                            stopTimer();
                            dispose();
                        }
                    }
                }
        );

        // Show first question
        showQuestion();

        // Start exam timer
        startTimer();
    }

    // =====================================================
    // SHOW QUESTION
    // =====================================================

    private void showQuestion() {

        if (questions.isEmpty()) {

            questionLabel.setText(
                    "No questions available."
            );

            nextButton.setEnabled(false);

            stopTimer();

            return;
        }

        Question question =
                questions.get(currentQuestion);

        questionNumberLabel.setText(
                "Question "
                        + (currentQuestion + 1)
                        + " of "
                        + questions.size()
        );

        questionLabel.setText(
                "<html>"
                        + question.getQuestionText()
                        + "</html>"
        );

        optionA.setText(
                "A. " + question.getOptionA()
        );

        optionB.setText(
                "B. " + question.getOptionB()
        );

        optionC.setText(
                "C. " + question.getOptionC()
        );

        optionD.setText(
                "D. " + question.getOptionD()
        );

        optionGroup.clearSelection();

        if (currentQuestion ==
                questions.size() - 1) {

            nextButton.setText("SUBMIT");

        } else {

            nextButton.setText("NEXT");
        }
    }

    // =====================================================
    // NEXT QUESTION
    // =====================================================

    private void nextQuestion() {

        Question question =
                questions.get(currentQuestion);

        char selectedAnswer = ' ';

        if (optionA.isSelected()) {

            selectedAnswer = 'A';

        } else if (optionB.isSelected()) {

            selectedAnswer = 'B';

        } else if (optionC.isSelected()) {

            selectedAnswer = 'C';

        } else if (optionD.isSelected()) {

            selectedAnswer = 'D';
        }

        // Make sure an answer is selected
        if (selectedAnswer == ' ') {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an answer.",
                    "Answer Required",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // Check answer
        if (selectedAnswer ==
                question.getCorrectAnswer()) {

            score++;
        }

        currentQuestion++;

        if (currentQuestion <
                questions.size()) {

            showQuestion();

        } else {

            finishQuiz();
        }
    }

    // =====================================================
    // START TIMER
    // =====================================================

    private void startTimer() {

        updateTimerLabel();

        examTimer = new Timer(
                1000,
                e -> {

                    timeRemaining--;

                    updateTimerLabel();

                    if (timeRemaining <= 0) {

                        stopTimer();

                        JOptionPane.showMessageDialog(
                                this,
                                "Time is over!\n"
                                        + "Your quiz will be submitted automatically.",
                                "Time Over",
                                JOptionPane.INFORMATION_MESSAGE
                        );

                        finishQuiz();
                    }
                }
        );

        examTimer.start();
    }

    // =====================================================
    // UPDATE TIMER
    // =====================================================

    private void updateTimerLabel() {

        int minutes =
                timeRemaining / 60;

        int seconds =
                timeRemaining % 60;

        timerLabel.setText(
                String.format(
                        "Time Left: %02d:%02d",
                        minutes,
                        seconds
                )
        );

        if (timeRemaining <= 5 * 60) {

            timerLabel.setForeground(
                    Color.RED
            );

        } else {

            timerLabel.setForeground(
                    new Color(0, 120, 0)
            );
        }
    }

    // =====================================================
    // STOP TIMER
    // =====================================================

    private void stopTimer() {

        if (examTimer != null) {

            examTimer.stop();
        }
    }

    // =====================================================
    // FINISH QUIZ
    // =====================================================

    private void finishQuiz() {

        stopTimer();

        ResultDAO resultDAO =
                new ResultDAO();

        resultDAO.saveResult(
                user.getId(),
                score,
                questions.size()
        );

        dispose();

        ResultFrame resultFrame =
                new ResultFrame(
                        user,
                        score,
                        questions.size()
                );

        resultFrame.setVisible(true);
    }
}

