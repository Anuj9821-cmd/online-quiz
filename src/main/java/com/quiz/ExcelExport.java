
package com.quiz;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.FileOutputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;

public class ExcelExport {

    public static void exportResults(JFrame parent) {

        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Save Quiz Results to Excel");

        chooser.setFileFilter(
                new FileNameExtensionFilter(
                        "Excel Workbook (*.xlsx)", "xlsx"
                )
        );

        chooser.setSelectedFile(
                new java.io.File("QuizResults.xlsx")
        );

        if (chooser.showSaveDialog(parent)
                != JFileChooser.APPROVE_OPTION) {
            return;
        }

        java.io.File file = chooser.getSelectedFile();

        String path = file.getAbsolutePath();

        if (!path.toLowerCase().endsWith(".xlsx")) {
            file = new java.io.File(path + ".xlsx");
        }

        if (file.exists()) {
            int choice = JOptionPane.showConfirmDialog(
                    parent,
                    "This file already exists. Replace it?",
                    "Confirm Overwrite",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice != JOptionPane.YES_OPTION) {
                return;
            }
        }

        String sql =
                "SELECT u.name, u.email, r.score, " +
                "r.total_questions, r.quiz_date " +
                "FROM results r " +
                "JOIN users u ON r.user_id = u.id " +
                "ORDER BY r.quiz_date DESC";

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) {
                throw new SQLException(
                        "Database connection failed."
                );
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery();
                 Workbook workbook = new XSSFWorkbook()) {

                Sheet sheet =
                        workbook.createSheet("Quiz Results");

                String[] headers = {
                        "Student Name",
                        "Email",
                        "Score",
                        "Total Questions",
                        "Percentage",
                        "Quiz Date"
                };

                CellStyle headerStyle =
                        workbook.createCellStyle();

                Font headerFont = workbook.createFont();
                headerFont.setBold(true);
                headerStyle.setFont(headerFont);

                Row headerRow = sheet.createRow(0);

                for (int i = 0; i < headers.length; i++) {
                    Cell cell = headerRow.createCell(i);
                    cell.setCellValue(headers[i]);
                    cell.setCellStyle(headerStyle);
                }

                int rowNumber = 1;

                SimpleDateFormat dateFormat =
                        new SimpleDateFormat(
                                "yyyy-MM-dd HH:mm:ss"
                        );

                while (rs.next()) {

                    Row row = sheet.createRow(rowNumber++);

                    int score = rs.getInt("score");
                    int total = rs.getInt("total_questions");

                    row.createCell(0).setCellValue(
                            rs.getString("name")
                    );

                    row.createCell(1).setCellValue(
                            rs.getString("email")
                    );

                    row.createCell(2).setCellValue(score);

                    row.createCell(3).setCellValue(total);

                    double percentage = total > 0
                            ? score * 100.0 / total
                            : 0.0;

                    row.createCell(4).setCellValue(percentage);

                    java.sql.Timestamp date =
                            rs.getTimestamp("quiz_date");

                    row.createCell(5).setCellValue(
                            date == null
                                    ? ""
                                    : dateFormat.format(date)
                    );
                }

                for (int i = 0; i < headers.length; i++) {
                    sheet.autoSizeColumn(i);
                }

                try (FileOutputStream output =
                             new FileOutputStream(file)) {

                    workbook.write(output);
                }

                JOptionPane.showMessageDialog(
                        parent,
                        "Results exported successfully!\n" +
                        "Records exported: " +
                        (rowNumber - 1) +
                        "\nFile: " + file.getAbsolutePath(),
                        "Export Complete",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    parent,
                    "Excel export failed:\n" + e.getMessage(),
                    "Export Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
