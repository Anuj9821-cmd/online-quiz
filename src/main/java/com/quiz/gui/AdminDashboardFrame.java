
package com.quiz.gui;

import com.quiz.ExcelExport;
import com.quiz.User;
import com.quiz.UserDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public class AdminDashboardFrame extends JFrame {

    private final User admin;
    private final UserDAO userDAO = new UserDAO();
    private final DefaultTableModel tableModel;
    private final JTable usersTable;
    private final JComboBox<String> roleCombo;
    private final JLabel studentCountLabel;
    private final JLabel teacherCountLabel;
    private final JLabel adminCountLabel;
    private final JLabel totalCountLabel;

    public AdminDashboardFrame(User admin) {
        this.admin = admin;

        setTitle("Online Quiz Platform - Admin Dashboard");
        setSize(1050, 680);
        setMinimumSize(new Dimension(900, 600));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(new Color(245, 247, 250));

        JLabel heading = new JLabel("ADMIN DASHBOARD", SwingConstants.CENTER);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 27));
        heading.setForeground(new Color(35, 47, 62));
        heading.setBorder(BorderFactory.createEmptyBorder(20, 10, 5, 10));
        add(heading, BorderLayout.NORTH);

        JPanel content = new JPanel(new BorderLayout(12, 12));
        content.setOpaque(false);
        content.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 20));
        add(content, BorderLayout.CENTER);

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setOpaque(false);

        JLabel welcome = new JLabel(
                "Welcome, " + admin.getName() + "  |  Administrator"
        );
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 16));
        topPanel.add(welcome, BorderLayout.NORTH);

        JPanel stats = new JPanel(new GridLayout(1, 4, 12, 0));
        stats.setOpaque(false);

        totalCountLabel = createStatCard(stats, "TOTAL USERS");
        studentCountLabel = createStatCard(stats, "STUDENTS");
        teacherCountLabel = createStatCard(stats, "TEACHERS");
        adminCountLabel = createStatCard(stats, "ADMINS");

        topPanel.add(stats, BorderLayout.CENTER);
        content.add(topPanel, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(
                new String[]{"ID", "Name", "Email", "Role"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        usersTable = new JTable(tableModel);
        usersTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        usersTable.setRowHeight(29);
        usersTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        usersTable.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 14)
        );
        usersTable.setFillsViewportHeight(true);

        content.add(new JScrollPane(usersTable), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout(10, 10));
        bottom.setOpaque(false);

        JPanel userActions = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 8, 5)
        );
        userActions.setOpaque(false);

        roleCombo = new JComboBox<>(
                new String[]{"STUDENT", "TEACHER", "ADMIN"}
        );

        JButton updateRoleButton = createButton(
                "Update Selected Role", new Color(45, 105, 220)
        );

        JButton deleteUserButton = createButton(
                "Delete Selected User", new Color(190, 55, 55)
        );

        JButton refreshButton = createButton(
                "Refresh Users", new Color(90, 100, 115)
        );

        userActions.add(new JLabel("New role:"));
        userActions.add(roleCombo);
        userActions.add(updateRoleButton);
        userActions.add(deleteUserButton);
        userActions.add(refreshButton);

        bottom.add(userActions, BorderLayout.NORTH);

        JPanel navigation = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 10, 5)
        );
        navigation.setOpaque(false);

        JButton questionsButton = createButton(
                "Question Management", new Color(120, 75, 190)
        );

        JButton leaderboardButton = createButton(
                "Leaderboard", new Color(40, 145, 115)
        );

        JButton exportButton = createButton(
                "Export Results to Excel", new Color(35, 130, 85)
        );

        JButton closeButton = createButton(
                "Close Dashboard", new Color(85, 90, 100)
        );

        navigation.add(questionsButton);
        navigation.add(leaderboardButton);
        navigation.add(exportButton);
        navigation.add(closeButton);

        bottom.add(navigation, BorderLayout.SOUTH);
        content.add(bottom, BorderLayout.SOUTH);

        usersTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()
                    && usersTable.getSelectedRow() >= 0) {

                roleCombo.setSelectedItem(
                        tableModel.getValueAt(
                                usersTable.getSelectedRow(), 3
                        ).toString().toUpperCase()
                );
            }
        });

        updateRoleButton.addActionListener(
                e -> updateSelectedRole()
        );

        deleteUserButton.addActionListener(
                e -> deleteSelectedUser()
        );

        refreshButton.addActionListener(
                e -> refreshDashboard()
        );

        questionsButton.addActionListener(e -> {
            QuestionManagementFrame frame =
                    new QuestionManagementFrame(admin);

            frame.setVisible(true);
        });

        leaderboardButton.addActionListener(e -> {
            LeaderboardFrame leaderboardFrame =
                    new LeaderboardFrame(admin);

            if (leaderboardFrame.isAccessGranted()) {
                leaderboardFrame.setVisible(true);
            }
        });

        exportButton.addActionListener(
                e -> ExcelExport.exportResults(this)
        );

        closeButton.addActionListener(e -> dispose());

        refreshDashboard();
    }

    private JLabel createStatCard(JPanel parent, String title) {
        JPanel card = new JPanel(new BorderLayout(4, 4));
        card.setBackground(Color.WHITE);

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(225, 229, 235)
                ),
                BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
        titleLabel.setForeground(new Color(100, 110, 125));

        JLabel valueLabel = new JLabel("0");
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 25));
        valueLabel.setForeground(new Color(40, 75, 130));

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        parent.add(card);

        return valueLabel;
    }

    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    private void refreshDashboard() {
        try {
            List<User> users = userDAO.getAllUsers();

            tableModel.setRowCount(0);

            for (User user : users) {
                tableModel.addRow(new Object[]{
                        user.getId(),
                        user.getName(),
                        user.getEmail(),
                        user.getRole()
                });
            }

            Map<String, Integer> counts = userDAO.getUserCounts();

            int students = counts.get("STUDENT");
            int teachers = counts.get("TEACHER");
            int admins = counts.get("ADMIN");

            studentCountLabel.setText(String.valueOf(students));
            teacherCountLabel.setText(String.valueOf(teachers));
            adminCountLabel.setText(String.valueOf(admins));
            totalCountLabel.setText(
                    String.valueOf(students + teachers + admins)
            );

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load users:\n" + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private int getSelectedUserId() {
        int row = usersTable.getSelectedRow();

        if (row < 0) {
            JOptionPane.showMessageDialog(
                    this, "Please select a user first."
            );
            return -1;
        }

        return Integer.parseInt(
                tableModel.getValueAt(row, 0).toString()
        );
    }

    private void updateSelectedRole() {
        int userId = getSelectedUserId();

        if (userId == -1) {
            return;
        }

        String newRole = roleCombo.getSelectedItem().toString();

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Change this user's role to " + newRole + "?",
                "Confirm Role Change",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            userDAO.updateUserRole(userId, newRole, admin.getId());

            JOptionPane.showMessageDialog(
                    this, "User role updated successfully."
            );

            refreshDashboard();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Unable to Update Role",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    private void deleteSelectedUser() {
        int userId = getSelectedUserId();

        if (userId == -1) {
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this user? "
                        + "This action cannot be undone.",
                "Confirm User Deletion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            userDAO.deleteUser(userId, admin.getId());

            JOptionPane.showMessageDialog(
                    this, "User deleted successfully."
            );

            refreshDashboard();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Unable to Delete User",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }
}
