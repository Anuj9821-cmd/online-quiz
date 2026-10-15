
package com.quiz.gui;

import com.quiz.LeaderboardDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

public class LeaderboardFrame extends JFrame {

    private JTable leaderboardTable;
    private JLabel statusLabel;

    public LeaderboardFrame() {
        setTitle("Online Quiz Platform - Leaderboard");
        setSize(850, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));

        Color background = new Color(245, 247, 250);
        Color headingColor = new Color(35, 47, 62);
        Color accentColor = new Color(52, 120, 246);

        getContentPane().setBackground(background);

        JLabel titleLabel = new JLabel(
                "Student Leaderboard", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titleLabel.setForeground(headingColor);
        titleLabel.setBorder(
                BorderFactory.createEmptyBorder(20, 10, 10, 10));
        add(titleLabel, BorderLayout.NORTH);

        leaderboardTable = new JTable();
        leaderboardTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        leaderboardTable.setRowHeight(30);
        leaderboardTable.setFillsViewportHeight(true);
        leaderboardTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);
        leaderboardTable.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 14));
        leaderboardTable.getTableHeader().setBackground(headingColor);
        leaderboardTable.getTableHeader().setForeground(Color.WHITE);
        leaderboardTable.setGridColor(new Color(220, 225, 232));

        JScrollPane scrollPane = new JScrollPane(leaderboardTable);
        scrollPane.setBorder(
                BorderFactory.createEmptyBorder(0, 20, 0, 20));
        add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setBackground(background);
        bottomPanel.setBorder(
                BorderFactory.createEmptyBorder(5, 20, 20, 20));

        statusLabel = new JLabel("Loading leaderboard...");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JButton refreshButton = new JButton("Refresh");
        refreshButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setBackground(accentColor);
        refreshButton.setFocusPainted(false);
        refreshButton.setCursor(
                new Cursor(Cursor.HAND_CURSOR));
        refreshButton.addActionListener(e -> loadLeaderboard());

        bottomPanel.add(statusLabel, BorderLayout.CENTER);
        bottomPanel.add(refreshButton, BorderLayout.EAST);
        add(bottomPanel, BorderLayout.SOUTH);

        loadLeaderboard();
    }

    private void loadLeaderboard() {
        try {
            leaderboardTable.setModel(
                    new LeaderboardDAO().getLeaderboard());

            DefaultTableCellRenderer renderer =
                    new DefaultTableCellRenderer();
            renderer.setHorizontalAlignment(SwingConstants.CENTER);

            for (int column = 0;
                 column < leaderboardTable.getColumnCount();
                 column++) {
                leaderboardTable.getColumnModel()
                        .getColumn(column)
                        .setCellRenderer(renderer);
            }

            int rows = leaderboardTable.getRowCount();

            if (rows == 0) {
                statusLabel.setText(
                        "No student quiz results found yet.");
            } else {
                statusLabel.setText("Students ranked: " + rows);
            }

        } catch (Exception e) {
            statusLabel.setText("Could not load leaderboard.");

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Leaderboard Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
