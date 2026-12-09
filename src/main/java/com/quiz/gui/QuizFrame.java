
package com.quiz.gui;

import com.quiz.Question;
import com.quiz.QuestionDAO;
import com.quiz.ResultDAO;
import com.quiz.User;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.util.List;

public class QuizFrame extends JFrame {

    private User user;
    private List<Question> questions;

    private int currentQuestion = 0;
    private int score = 0;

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
    private RoundButton themeButton;

    private ButtonGroup optionGroup;

    private JPanel mainPanel;
    private JPanel topPanel;
    private JPanel topRightPanel;
    private JPanel centerPanel;
    private JPanel questionPanel;
    private JPanel optionsPanel;
    private JPanel bottomPanel;

    private boolean darkMode = true;

    public QuizFrame(User user) {

        this.user = user;

        QuestionDAO questionDAO = new QuestionDAO();
        questions = questionDAO.getAllQuestions();

        setTitle("Online Quiz - " + user.getName());
        setSize(850, 600);
        setMinimumSize(new Dimension(700, 500));
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);

        mainPanel = new JPanel(new BorderLayout(15, 15));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(25, 30, 25, 30)
        );

        topPanel = new JPanel(new BorderLayout());

        questionNumberLabel = new JLabel();
        questionNumberLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 19)
        );

        timerLabel = new JLabel();
        timerLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 21)
        );

        themeButton = new RoundButton();
        themeButton.setToolTipText("Switch to light mode");
        themeButton.addActionListener(e -> toggleTheme());

        topRightPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 15, 0)
        );

        topRightPanel.add(timerLabel);
        topRightPanel.add(themeButton);

        topPanel.add(questionNumberLabel, BorderLayout.WEST);
        topPanel.add(topRightPanel, BorderLayout.EAST);

        questionPanel = new JPanel(new BorderLayout());

        questionPanel.setBorder(
                BorderFactory.createEmptyBorder(25, 5, 15, 5)
        );

        questionLabel = new JLabel();
        questionLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 23)
        );

        questionPanel.add(questionLabel, BorderLayout.CENTER);

        optionsPanel = new JPanel(
                new GridLayout(4, 1, 0, 12)
        );

        optionA = new JRadioButton();
        optionB = new JRadioButton();
        optionC = new JRadioButton();
        optionD = new JRadioButton();

        Font optionFont = new Font(
                "Segoe UI", Font.PLAIN, 19
        );

        optionA.setFont(optionFont);
        optionB.setFont(optionFont);
        optionC.setFont(optionFont);
        optionD.setFont(optionFont);

        optionA.setFocusPainted(false);
        optionB.setFocusPainted(false);
        optionC.setFocusPainted(false);
        optionD.setFocusPainted(false);

        optionGroup = new ButtonGroup();

        optionGroup.add(optionA);
        optionGroup.add(optionB);
        optionGroup.add(optionC);
        optionGroup.add(optionD);

        optionsPanel.add(optionA);
        optionsPanel.add(optionB);
        optionsPanel.add(optionC);
        optionsPanel.add(optionD);

        centerPanel = new JPanel(
                new BorderLayout(10, 10)
        );

        centerPanel.add(questionPanel, BorderLayout.NORTH);
        centerPanel.add(optionsPanel, BorderLayout.CENTER);

        bottomPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        nextButton = new JButton("NEXT");

        nextButton.setFont(
                new Font("Segoe UI", Font.BOLD, 16)
        );

        nextButton.setPreferredSize(
                new Dimension(150, 48)
        );

        nextButton.setFocusPainted(false);
        nextButton.setBorderPainted(false);

        nextButton.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        bottomPanel.add(nextButton);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        nextButton.addActionListener(
                e -> nextQuestion()
        );

        addWindowListener(
                new java.awt.event.WindowAdapter() {

                    @Override
                    public void windowClosing(
                            java.awt.event.WindowEvent e
                    ) {

                        int choice = JOptionPane.showConfirmDialog(
                                QuizFrame.this,
                                "Are you sure you want to exit the quiz?",
                                "Exit Quiz",
                                JOptionPane.YES_NO_OPTION
                        );

                        if (choice == JOptionPane.YES_OPTION) {
                            stopTimer();
                            dispose();
                        }
                    }
                }
        );

        applyTheme();
        showQuestion();
        startTimer();
    }

    private class RoundButton extends JButton {

        private boolean showMoon = true;

        public RoundButton() {

            setText("");

            setPreferredSize(new Dimension(48, 48));
            setMinimumSize(new Dimension(48, 48));
            setMaximumSize(new Dimension(48, 48));

            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setOpaque(false);

            setCursor(
                    new Cursor(Cursor.HAND_CURSOR)
            );
        }

        public void setDarkIcon(boolean dark) {

            showMoon = !dark;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            int size = Math.min(getWidth(), getHeight());

            g2.setColor(getBackground());

            g2.fill(
                    new Ellipse2D.Double(
                            1, 1,
                            size - 2,
                            size - 2
                    )
            );

            g2.setColor(getForeground());

            if (showMoon) {

                g2.fillOval(15, 12, 20, 20);

                g2.setColor(getBackground());

                g2.fillOval(21, 9, 20, 20);

            } else {

                g2.setStroke(
                        new BasicStroke(2.5f)
                );

                g2.drawLine(24, 7, 24, 12);
                g2.drawLine(24, 36, 24, 41);

                g2.drawLine(7, 24, 12, 24);
                g2.drawLine(36, 24, 41, 24);

                g2.drawLine(12, 12, 16, 16);
                g2.drawLine(32, 32, 36, 36);

                g2.drawLine(12, 36, 16, 32);
                g2.drawLine(32, 16, 36, 12);

                g2.fillOval(17, 17, 14, 14);
            }

            g2.dispose();
        }
    }

    private void toggleTheme() {

        darkMode = !darkMode;

        applyTheme();
    }

    private void applyTheme() {

        Color background;
        Color foreground;
        Color optionBackground;
        Color buttonBackground;
        Color borderColor;

        if (darkMode) {

            background = new Color(25, 29, 38);
            foreground = new Color(245, 247, 250);
            optionBackground = new Color(43, 49, 62);
            buttonBackground = new Color(55, 115, 220);
            borderColor = new Color(60, 68, 82);

        } else {

            background = new Color(245, 247, 250);
            foreground = new Color(35, 47, 62);
            optionBackground = Color.WHITE;
            buttonBackground = new Color(52, 120, 246);
            borderColor = new Color(220, 225, 232);
        }

        mainPanel.setBackground(background);
        topPanel.setBackground(background);
        topRightPanel.setBackground(background);
        centerPanel.setBackground(background);
        questionPanel.setBackground(background);
        optionsPanel.setBackground(background);
        bottomPanel.setBackground(background);

        questionNumberLabel.setForeground(foreground);
        questionLabel.setForeground(foreground);

        JRadioButton[] options = {
                optionA, optionB, optionC, optionD
        };

        for (JRadioButton option : options) {

            option.setBackground(optionBackground);
            option.setForeground(foreground);
            option.setOpaque(true);

            // REMOVE THE SQUARE FOCUS OUTLINE
            option.setFocusPainted(false);

            option.setBorder(
                    BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(
                                    borderColor, 1
                            ),
                            BorderFactory.createEmptyBorder(
                                    12, 12, 12, 12
                            )
                    )
            );
        }

        if (timeRemaining <= 5 * 60) {

            timerLabel.setForeground(Color.RED);

        } else {

            timerLabel.setForeground(
                    darkMode
                            ? new Color(110, 220, 145)
                            : new Color(0, 130, 70)
            );
        }

        themeButton.setDarkIcon(darkMode);

        themeButton.setBackground(
                darkMode
                        ? new Color(65, 75, 95)
                        : new Color(225, 232, 245)
        );

        themeButton.setForeground(
                darkMode
                        ? Color.WHITE
                        : new Color(35, 47, 62)
        );

        themeButton.setToolTipText(
                darkMode
                        ? "Switch to light mode"
                        : "Switch to dark mode"
        );

        nextButton.setBackground(buttonBackground);
        nextButton.setForeground(Color.WHITE);

        mainPanel.revalidate();
        mainPanel.repaint();
    }

    private void showQuestion() {

        if (questions.isEmpty()) {

            questionLabel.setText("No questions available.");
            nextButton.setEnabled(false);

            stopTimer();

            return;
        }

        Question question = questions.get(currentQuestion);

        questionNumberLabel.setText(
                "Question " + (currentQuestion + 1)
                        + " of " + questions.size()
        );

        questionLabel.setText(
                "<html>" + question.getQuestionText() + "</html>"
        );

        optionA.setText("A. " + question.getOptionA());
        optionB.setText("B. " + question.getOptionB());
        optionC.setText("C. " + question.getOptionC());
        optionD.setText("D. " + question.getOptionD());

        optionGroup.clearSelection();

        if (currentQuestion == questions.size() - 1) {

            nextButton.setText("SUBMIT");

        } else {

            nextButton.setText("NEXT");
        }

        applyTheme();
    }

    private void nextQuestion() {

        if (questions.isEmpty()) {
            return;
        }

        Question question = questions.get(currentQuestion);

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

        if (selectedAnswer == ' ') {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an answer.",
                    "Answer Required",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (selectedAnswer == question.getCorrectAnswer()) {
            score++;
        }

        currentQuestion++;

        if (currentQuestion < questions.size()) {

            showQuestion();

        } else {

            finishQuiz();
        }
    }

    private void startTimer() {

        updateTimerLabel();

        examTimer = new Timer(1000, e -> {

            timeRemaining--;

            updateTimerLabel();

            if (timeRemaining <= 0) {

                stopTimer();

                JOptionPane.showMessageDialog(
                        this,
                        "Time is over!\nYour quiz will be submitted automatically.",
                        "Time Over",
                        JOptionPane.INFORMATION_MESSAGE
                );

                finishQuiz();
            }
        });

        examTimer.start();
    }

    private void updateTimerLabel() {

        int minutes = timeRemaining / 60;
        int seconds = timeRemaining % 60;

        timerLabel.setText(
                String.format(
                        "Time Left: %02d:%02d",
                        minutes,
                        seconds
                )
        );

        if (timeRemaining <= 5 * 60) {

            timerLabel.setForeground(Color.RED);

        } else {

            timerLabel.setForeground(
                    darkMode
                            ? new Color(110, 220, 145)
                            : new Color(0, 130, 70)
            );
        }
    }

    private void stopTimer() {

        if (examTimer != null) {
            examTimer.stop();
        }
    }

    private void finishQuiz() {

        stopTimer();

        ResultDAO resultDAO = new ResultDAO();

        resultDAO.saveResult(
                user.getId(),
                score,
                questions.size()
        );

        dispose();

        ResultFrame resultFrame = new ResultFrame(
                user,
                score,
                questions.size()
        );

        resultFrame.setVisible(true);
    }
}
