package com.quiz.gui;

import com.quiz.LoginDAO;

import javax.swing.*;
import java.awt.*;

public class RegistrationFrame extends JFrame {

    private JTextField nameField;
    private JTextField emailField;

    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;

    private JButton registerButton;
    private JButton backButton;

    private boolean darkMode = false;

    // Light theme
    private final Color LIGHT_BACKGROUND =
            new Color(245, 247, 250);

    private final Color LIGHT_PANEL =
            Color.WHITE;

    private final Color LIGHT_TEXT =
            new Color(35, 35, 35);

    // Dark theme
    private final Color DARK_BACKGROUND =
            new Color(30, 34, 42);

    private final Color DARK_PANEL =
            new Color(43, 47, 56);

    private final Color DARK_TEXT =
            Color.WHITE;

    private JPanel mainPanel;
    private JPanel cardPanel;

    private JLabel titleLabel;
    private JLabel subtitleLabel;

    private JLabel nameLabel;
    private JLabel emailLabel;
    private JLabel passwordLabel;
    private JLabel confirmPasswordLabel;

    private JButton themeButton;


    public RegistrationFrame() {

        setTitle("Create Account");
        setSize(500, 600);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setLocationRelativeTo(null);
        setResizable(false);

        createUI();
    }


    // =====================================================
    // CREATE UI
    // =====================================================

    private void createUI() {

        mainPanel =
                new JPanel(new GridBagLayout());

        mainPanel.setBackground(
                LIGHT_BACKGROUND
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(8, 10, 8, 10);

        gbc.fill =
                GridBagConstraints.HORIZONTAL;


        // =================================================
        // CARD
        // =================================================

        cardPanel =
                new JPanel(new GridBagLayout());

        cardPanel.setBackground(
                LIGHT_PANEL
        );

        cardPanel.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                new Color(220, 224, 230)
                        ),

                        BorderFactory.createEmptyBorder(
                                20, 35, 20, 35
                        )
                )
        );


        GridBagConstraints cardGbc =
                new GridBagConstraints();

        cardGbc.insets =
                new Insets(6, 8, 6, 8);

        cardGbc.fill =
                GridBagConstraints.HORIZONTAL;


        // =================================================
        // TITLE
        // =================================================

        titleLabel =
                new JLabel(
                        "CREATE ACCOUNT",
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

        cardGbc.gridx = 0;
        cardGbc.gridy = 0;
        cardGbc.gridwidth = 2;

        cardPanel.add(
                titleLabel,
                cardGbc
        );


        // =================================================
        // SUBTITLE
        // =================================================

        subtitleLabel =
                new JLabel(
                        "Register to start taking quizzes",
                        SwingConstants.CENTER
                );

        subtitleLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        13
                )
        );

        subtitleLabel.setForeground(
                new Color(100, 105, 115)
        );

        cardGbc.gridy = 1;

        cardPanel.add(
                subtitleLabel,
                cardGbc
        );


        // =================================================
        // NAME
        // =================================================

        nameLabel =
                new JLabel("Full Name");

        nameLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        cardGbc.gridy = 2;

        cardPanel.add(
                nameLabel,
                cardGbc
        );


        nameField =
                new JTextField();

        nameField.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        15
                )
        );

        nameField.setPreferredSize(
                new Dimension(300, 38)
        );

        cardGbc.gridy = 3;

        cardPanel.add(
                nameField,
                cardGbc
        );


        // =================================================
        // EMAIL
        // =================================================

        emailLabel =
                new JLabel("Email");

        emailLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        cardGbc.gridy = 4;

        cardPanel.add(
                emailLabel,
                cardGbc
        );


        emailField =
                new JTextField();

        emailField.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        15
                )
        );

        emailField.setPreferredSize(
                new Dimension(300, 38)
        );

        cardGbc.gridy = 5;

        cardPanel.add(
                emailField,
                cardGbc
        );


        // =================================================
        // PASSWORD
        // =================================================

        passwordLabel =
                new JLabel("Password");

        passwordLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        cardGbc.gridy = 6;

        cardPanel.add(
                passwordLabel,
                cardGbc
        );


        passwordField =
                new JPasswordField();

        passwordField.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        15
                )
        );

        passwordField.setPreferredSize(
                new Dimension(300, 38)
        );

        cardGbc.gridy = 7;

        cardPanel.add(
                passwordField,
                cardGbc
        );


        // =================================================
        // CONFIRM PASSWORD
        // =================================================

        confirmPasswordLabel =
                new JLabel("Confirm Password");

        confirmPasswordLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        cardGbc.gridy = 8;

        cardPanel.add(
                confirmPasswordLabel,
                cardGbc
        );


        confirmPasswordField =
                new JPasswordField();

        confirmPasswordField.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        15
                )
        );

        confirmPasswordField.setPreferredSize(
                new Dimension(300, 38)
        );

        cardGbc.gridy = 9;

        cardPanel.add(
                confirmPasswordField,
                cardGbc
        );


        // =================================================
        // REGISTER BUTTON
        // =================================================

        registerButton =
                new JButton("REGISTER");

        registerButton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        15
                )
        );

        registerButton.setForeground(
                Color.WHITE
        );

        registerButton.setBackground(
                new Color(35, 90, 180)
        );

        registerButton.setFocusPainted(false);

        registerButton.setPreferredSize(
                new Dimension(300, 42)
        );

        cardGbc.gridy = 10;

        cardPanel.add(
                registerButton,
                cardGbc
        );


        // =================================================
        // BACK BUTTON
        // =================================================

        backButton =
                new JButton(
                        "BACK TO LOGIN"
                );

        backButton.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        13
                )
        );

        backButton.setForeground(
                new Color(35, 90, 180)
        );

        backButton.setBorderPainted(false);
        backButton.setContentAreaFilled(false);
        backButton.setFocusPainted(false);

        cardGbc.gridy = 11;

        cardPanel.add(
                backButton,
                cardGbc
        );


        // =================================================
        // THEME BUTTON
        // =================================================

        themeButton =
                new JButton(
                        "🌙 Dark Mode"
                );

        themeButton.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        themeButton.setFocusPainted(false);

        cardGbc.gridy = 12;

        cardPanel.add(
                themeButton,
                cardGbc
        );


        // =================================================
        // ADD CARD TO MAIN PANEL
        // =================================================

        gbc.gridx = 0;
        gbc.gridy = 0;

        mainPanel.add(
                cardPanel,
                gbc
        );

        add(mainPanel);


        // =================================================
        // BUTTON ACTIONS
        // =================================================

        registerButton.addActionListener(
                e -> register()
        );

        backButton.addActionListener(
                e -> backToLogin()
        );

        themeButton.addActionListener(
                e -> toggleTheme()
        );
    }


    // =====================================================
    // REGISTER
    // =====================================================

    private void register() {

        String name =
                nameField.getText().trim();

        String email =
                emailField.getText().trim();

        String password =
                new String(
                        passwordField.getPassword()
                );

        String confirmPassword =
                new String(
                        confirmPasswordField.getPassword()
                );


        // Empty fields
        if (name.isEmpty()
                || email.isEmpty()
                || password.isEmpty()
                || confirmPassword.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields.",
                    "Registration",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        // Password check
        if (!password.equals(confirmPassword)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Passwords do not match.",
                    "Registration",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        // Basic email validation
        if (!email.contains("@")
                || !email.contains(".")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid email address.",
                    "Registration",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        // Register user
        LoginDAO loginDAO =
                new LoginDAO();

        boolean success =
                loginDAO.register(
                        name,
                        email,
                        password
                );


        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Account created successfully!\n"
                            + "You can now login.",
                    "Registration Successful",
                    JOptionPane.INFORMATION_MESSAGE
            );

            dispose();

            LoginFrame loginFrame =
                    new LoginFrame();

            loginFrame.setVisible(true);

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Registration failed.\n"
                            + "The email may already be registered.",
                    "Registration Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // =====================================================
    // BACK TO LOGIN
    // =====================================================

    private void backToLogin() {

        dispose();

        LoginFrame loginFrame =
                new LoginFrame();

        loginFrame.setVisible(true);
    }


    // =====================================================
    // THEME SWITCH
    // =====================================================

    private void toggleTheme() {

        darkMode = !darkMode;

        if (darkMode) {

            mainPanel.setBackground(
                    DARK_BACKGROUND
            );

            cardPanel.setBackground(
                    DARK_PANEL
            );

            titleLabel.setForeground(
                    new Color(100, 170, 255)
            );

            subtitleLabel.setForeground(
                    new Color(190, 195, 205)
            );

            nameLabel.setForeground(
                    DARK_TEXT
            );

            emailLabel.setForeground(
                    DARK_TEXT
            );

            passwordLabel.setForeground(
                    DARK_TEXT
            );

            confirmPasswordLabel.setForeground(
                    DARK_TEXT
            );

            nameField.setBackground(
                    new Color(55, 60, 70)
            );

            nameField.setForeground(
                    Color.WHITE
            );

            emailField.setBackground(
                    new Color(55, 60, 70)
            );

            emailField.setForeground(
                    Color.WHITE
            );

            passwordField.setBackground(
                    new Color(55, 60, 70)
            );

            passwordField.setForeground(
                    Color.WHITE
            );

            confirmPasswordField.setBackground(
                    new Color(55, 60, 70)
            );

            confirmPasswordField.setForeground(
                    Color.WHITE
            );

            themeButton.setText(
                    "☀ Light Mode"
            );

        } else {

            mainPanel.setBackground(
                    LIGHT_BACKGROUND
            );

            cardPanel.setBackground(
                    LIGHT_PANEL
            );

            titleLabel.setForeground(
                    new Color(35, 90, 180)
            );

            subtitleLabel.setForeground(
                    new Color(100, 105, 115)
            );

            nameLabel.setForeground(
                    LIGHT_TEXT
            );

            emailLabel.setForeground(
                    LIGHT_TEXT
            );

            passwordLabel.setForeground(
                    LIGHT_TEXT
            );

            confirmPasswordLabel.setForeground(
                    LIGHT_TEXT
            );

            nameField.setBackground(
                    Color.WHITE
            );

            nameField.setForeground(
                    Color.BLACK
            );

            emailField.setBackground(
                    Color.WHITE
            );

            emailField.setForeground(
                    Color.BLACK
            );

            passwordField.setBackground(
                    Color.WHITE
            );

            passwordField.setForeground(
                    Color.BLACK
            );

            confirmPasswordField.setBackground(
                    Color.WHITE
            );

            confirmPasswordField.setForeground(
                    Color.BLACK
            );

            themeButton.setText(
                    "🌙 Dark Mode"
            );
        }

        mainPanel.repaint();
        cardPanel.repaint();
    }


    // =====================================================
    // MAIN
    // =====================================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                () -> {

                    RegistrationFrame frame =
                            new RegistrationFrame();

                    frame.setVisible(true);
                }
        );
    }
}