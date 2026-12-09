
package com.quiz.gui;

import com.quiz.LoginDAO;
import com.quiz.User;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField emailField;
    private JPasswordField passwordField;

    private boolean darkMode = false;

    private Color backgroundColor = new Color(245, 247, 250);
    private Color panelColor = Color.WHITE;
    private Color textColor = new Color(35, 35, 35);

    private JPanel mainPanel;
    private JPanel cardPanel;

    private JLabel titleLabel;
    private JLabel subtitleLabel;
    private JLabel emailLabel;
    private JLabel passwordLabel;

    private JButton loginButton;
    private JButton registerButton;
    private JButton themeButton;
    private JButton questionManagementButton;

    public LoginFrame() {
        setTitle("Online Quiz Platform");
        setSize(500, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        createUI();
    }

    private void createUI() {

        mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(backgroundColor);
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );

        cardPanel = new JPanel(new GridBagLayout());
        cardPanel.setBackground(panelColor);
        cardPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(225, 228, 235)
                        ),
                        BorderFactory.createEmptyBorder(
                                25, 30, 25, 30
                        )
                )
        );

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(7, 0, 7, 0);

        titleLabel = new JLabel("ONLINE QUIZ PLATFORM");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 23));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setForeground(textColor);

        gbc.gridy = 0;
        cardPanel.add(titleLabel, gbc);

        subtitleLabel = new JLabel("Login to continue");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        subtitleLabel.setForeground(textColor);

        gbc.gridy = 1;
        cardPanel.add(subtitleLabel, gbc);

        emailLabel = new JLabel("Email Address");
        emailLabel.setFont(new Font("Arial", Font.BOLD, 13));
        emailLabel.setForeground(textColor);

        gbc.gridy = 2;
        cardPanel.add(emailLabel, gbc);

        emailField = new JTextField();
        emailField.setFont(new Font("Arial", Font.PLAIN, 14));
        emailField.setPreferredSize(new Dimension(300, 35));
        emailField.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(200, 205, 215)
                        ),
                        BorderFactory.createEmptyBorder(5, 8, 5, 8)
                )
        );

        gbc.gridy = 3;
        cardPanel.add(emailField, gbc);

        passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 13));
        passwordLabel.setForeground(textColor);

        gbc.gridy = 4;
        cardPanel.add(passwordLabel, gbc);

        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordField.setPreferredSize(new Dimension(300, 35));
        passwordField.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(200, 205, 215)
                        ),
                        BorderFactory.createEmptyBorder(5, 8, 5, 8)
                )
        );

        gbc.gridy = 5;
        cardPanel.add(passwordField, gbc);

        loginButton = new JButton("Login");
        styleButton(loginButton, new Color(45, 105, 220));

        gbc.gridy = 6;
        gbc.insets = new Insets(15, 0, 7, 0);
        cardPanel.add(loginButton, gbc);

        registerButton = new JButton("Create New Account");
        styleButton(registerButton, new Color(40, 160, 105));

        gbc.gridy = 7;
        gbc.insets = new Insets(7, 0, 7, 0);
        cardPanel.add(registerButton, gbc);

        themeButton = new JButton("Switch to Dark Mode");
        styleButton(themeButton, new Color(100, 105, 115));

        gbc.gridy = 8;
        cardPanel.add(themeButton, gbc);

        questionManagementButton =
                new JButton("Admin / Teacher Panel");

        styleButton(
                questionManagementButton,
                new Color(120, 75, 190)
        );

        gbc.gridy = 9;
        cardPanel.add(questionManagementButton, gbc);

        GridBagConstraints mainGbc = new GridBagConstraints();
        mainGbc.gridx = 0;
        mainGbc.gridy = 0;
        mainGbc.fill = GridBagConstraints.HORIZONTAL;
        mainGbc.weightx = 1.0;

        mainPanel.add(cardPanel, mainGbc);
        add(mainPanel);

        loginButton.addActionListener(e -> login());
        passwordField.addActionListener(e -> login());

        registerButton.addActionListener(e -> {
            dispose();

            RegistrationFrame registrationFrame =
                    new RegistrationFrame();

            registrationFrame.setVisible(true);
        });

        themeButton.addActionListener(e -> toggleTheme());

        questionManagementButton.addActionListener(
                e -> openTeacherPanel()
        );
    }

    private void styleButton(JButton button, Color color) {
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setPreferredSize(new Dimension(300, 38));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private User authenticate() {

        String email = emailField.getText().trim();
        String password =
                new String(passwordField.getPassword());

        if (email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter both email and password.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
            );
            return null;
        }

        User user = new LoginDAO().login(email, password);

        if (user == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Invalid email or password.",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }

        return user;
    }

    private void login() {

        try {
            User user = authenticate();

            if (user == null) {
                return;
            }

            String role = user.getRole();

            if ("ADMIN".equalsIgnoreCase(role)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Welcome, " + user.getName() + "!\nRole: ADMIN",
                        "Login Successful",
                        JOptionPane.INFORMATION_MESSAGE
                );

                dispose();

                AdminDashboardFrame dashboard =
                        new AdminDashboardFrame(user);

                dashboard.setVisible(true);

            } else if ("TEACHER".equalsIgnoreCase(role)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Welcome, " + user.getName() + "!\nRole: TEACHER",
                        "Login Successful",
                        JOptionPane.INFORMATION_MESSAGE
                );

                dispose();

                QuestionManagementFrame frame =
                        new QuestionManagementFrame(user);

                frame.setLocationRelativeTo(null);
                frame.setVisible(true);

            } else if ("STUDENT".equalsIgnoreCase(role)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Welcome, " + user.getName() + "!",
                        "Login Successful",
                        JOptionPane.INFORMATION_MESSAGE
                );

                dispose();

                QuizFrame quizFrame = new QuizFrame(user);
                quizFrame.setVisible(true);

            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Your account has an unrecognized role. "
                                + "Please contact the administrator.",
                        "Access Denied",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Unable to log in. Please check your database connection.\n"
                            + ex.getMessage(),
                    "Login Error",
                    JOptionPane.ERROR_MESSAGE
            );

            ex.printStackTrace();
        }
    }

    private void openTeacherPanel() {

        try {
            User user = authenticate();

            if (user == null) {
                return;
            }

            String role = user.getRole();

            if ("ADMIN".equalsIgnoreCase(role)) {

                AdminDashboardFrame dashboard =
                        new AdminDashboardFrame(user);

                dashboard.setVisible(true);

            } else if ("TEACHER".equalsIgnoreCase(role)) {

                QuestionManagementFrame frame =
                        new QuestionManagementFrame(user);

                frame.setLocationRelativeTo(this);
                frame.setVisible(true);

            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Access denied! Only teachers and admins "
                                + "can open this panel.",
                        "Unauthorized Access",
                        JOptionPane.WARNING_MESSAGE
                );
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Unable to verify your account.\n"
                            + ex.getMessage(),
                    "Login Error",
                    JOptionPane.ERROR_MESSAGE
            );

            ex.printStackTrace();
        }
    }

    private void toggleTheme() {

        darkMode = !darkMode;

        if (darkMode) {
            backgroundColor = new Color(30, 34, 42);
            panelColor = new Color(43, 47, 56);
            textColor = Color.WHITE;

            themeButton.setText("Switch to Light Mode");

        } else {
            backgroundColor = new Color(245, 247, 250);
            panelColor = Color.WHITE;
            textColor = new Color(35, 35, 35);

            themeButton.setText("Switch to Dark Mode");
        }

        mainPanel.setBackground(backgroundColor);
        cardPanel.setBackground(panelColor);

        titleLabel.setForeground(textColor);
        subtitleLabel.setForeground(textColor);
        emailLabel.setForeground(textColor);
        passwordLabel.setForeground(textColor);

        cardPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                darkMode
                                        ? new Color(75, 80, 90)
                                        : new Color(225, 228, 235)
                        ),
                        BorderFactory.createEmptyBorder(
                                25, 30, 25, 30
                        )
                )
        );

        repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LoginFrame frame = new LoginFrame();
            frame.setVisible(true);
        });
    }
}
