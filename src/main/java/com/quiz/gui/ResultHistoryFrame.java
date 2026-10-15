package com.quiz.gui;

import com.quiz.ResultDAO;
import com.quiz.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ResultHistoryFrame extends JFrame {

    private User user;

    private JTable resultTable;
    private DefaultTableModel tableModel;

    public ResultHistoryFrame(User user) {

        this.user = user;

        setTitle("Result History");

        setSize(700, 450);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setLocationRelativeTo(null);

        createUI();

        loadResults();
    }


    // =====================================================
    // CREATE UI
    // =====================================================

    private void createUI() {

        JPanel mainPanel =
                new JPanel(new BorderLayout(15, 15));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        20, 20, 20, 20
                )
        );


        // =================================================
        // TITLE
        // =================================================

        JLabel titleLabel =
                new JLabel(
                        "MY RESULT HISTORY",
                        SwingConstants.CENTER
                );

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );

        titleLabel.setForeground(
                new Color(35, 90, 180)
        );

        mainPanel.add(
                titleLabel,
                BorderLayout.NORTH
        );


        // =================================================
        // TABLE
        // =================================================

        String[] columns = {

                "Attempt",
                "Score",
                "Total Questions",
                "Percentage",
                "Date"
        };


        tableModel =
                new DefaultTableModel(
                        columns,
                        0
                ) {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column) {

                        return false;
                    }
                };


        resultTable =
                new JTable(tableModel);


        resultTable.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );


        resultTable.setRowHeight(30);


        resultTable.getTableHeader()
                .setFont(
                        new Font(
                                "Arial",
                                Font.BOLD,
                                14
                        )
                );


        resultTable.getTableHeader()
                .setBackground(
                        new Color(35, 90, 180)
                );


        resultTable.getTableHeader()
                .setForeground(
                        Color.WHITE
                );


        resultTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );


        JScrollPane scrollPane =
                new JScrollPane(
                        resultTable
                );


        mainPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );


        // =================================================
        // CLOSE BUTTON
        // =================================================

        JButton closeButton =
                new JButton("CLOSE");


        closeButton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );


        closeButton.setPreferredSize(
                new Dimension(120, 40)
        );


        closeButton.addActionListener(
                e -> dispose()
        );


        JPanel bottomPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT
                        )
                );


        bottomPanel.add(
                closeButton
        );


        mainPanel.add(
                bottomPanel,
                BorderLayout.SOUTH
        );


        add(mainPanel);
    }


    // =====================================================
    // LOAD RESULTS
    // =====================================================

    private void loadResults() {

        ResultDAO resultDAO =
                new ResultDAO();


        ResultSet result =
                resultDAO.getResultHistory(
                        user.getId()
                );


        if (result == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Could not load result history.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }


        int attempt = 1;


        try {

            while (result.next()) {

                int score =
                        result.getInt("score");


                int totalQuestions =
                        result.getInt(
                                "total_questions"
                        );


                double percentage =
                        ((double) score
                                / totalQuestions)
                                * 100;


                String date =
                        result.getTimestamp(
                                "quiz_date"
                        ).toString();


                Object[] row = {

                        attempt,

                        score,

                        totalQuestions,

                        String.format(
                                "%.2f%%",
                                percentage
                        ),

                        date
                };


                tableModel.addRow(row);


                attempt++;
            }


            result.close();


            if (tableModel.getRowCount() == 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "You have not completed any quizzes yet.",
                        "Result History",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }


        } catch (SQLException e) {

            System.out.println(
                    "Could not read result history!"
            );

            e.printStackTrace();


            JOptionPane.showMessageDialog(
                    this,
                    "Error while loading results.",
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // =====================================================
    // MAIN
    // =====================================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                () -> {

                    // Temporary test user
                    // Replace ID if necessary

                    User testUser =
                            new User(
                                    1,
                                    "Test User",
                                    "test@gmail.com",
                                    "1234"
                            );


                    ResultHistoryFrame frame =
                            new ResultHistoryFrame(
                                    testUser
                            );


                    frame.setVisible(true);
                }
        );
    }
}