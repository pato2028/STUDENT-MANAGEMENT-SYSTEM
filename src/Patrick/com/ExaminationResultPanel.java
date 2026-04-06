package Patrick.com;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;

public class ExaminationResultPanel extends JPanel {

    private ExaminationResultService resultService;
    private JTable table;
    private DefaultTableModel tableModel;

    public ExaminationResultPanel(ExaminationResultService resultService) {
        this.resultService = resultService;

        // ===== PANEL STYLING =====
        setLayout(new BorderLayout());
        setBackground(new Color(245, 247, 250)); // soft light gray

        // ===== TITLE =====
        JLabel title = new JLabel("Examination Results Management", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(new Color(33, 150, 243)); // deep blue
        title.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        add(title, BorderLayout.NORTH);

        // ===== TABLE =====
        tableModel = new DefaultTableModel(
                new String[]{"Result ID", "Enrollment ID", "Student ID", "Course ID", "Marks", "Grade"}, 0
        );
        table = new JTable(tableModel);
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setSelectionBackground(new Color(144, 202, 249)); // sky blue
        table.setSelectionForeground(Color.BLACK);

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(new Color(30, 136, 229)); // darker blue
        header.setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(Color.WHITE);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        add(scrollPane, BorderLayout.CENTER);

        // ===== BUTTON PANEL =====
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 12));
        buttonPanel.setBackground(new Color(245, 247, 250));

        JButton addButton = createButton("Add Result", new Color(76, 175, 80)); // green
        JButton refreshButton = createButton("Refresh", new Color(96, 125, 139)); // gray-blue

        buttonPanel.add(addButton);
        buttonPanel.add(refreshButton);
        add(buttonPanel, BorderLayout.SOUTH);

        // ===== ACTIONS =====
        addButton.addActionListener(e -> openAddResultDialog());
        refreshButton.addActionListener(e -> refreshTable());

        // initial load
        refreshTable();
    }

    // ===== BUTTON STYLING =====
    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setForeground(Color.WHITE);
        btn.setBackground(color);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setPreferredSize(new Dimension(140, 38));
        btn.setBorder(BorderFactory.createEmptyBorder());
        return btn;
    }

    // ===== REFRESH TABLE =====
    private void refreshTable() {
        try {
            tableModel.setRowCount(0);
            List<ExaminationResult> results = resultService.getAllResults();
            for (ExaminationResult r : results) {
                tableModel.addRow(new Object[]{
                        r.getResultId(),
                        r.getEnrollmentId(),
                        r.getStudentId(),
                        r.getCourseId(),
                        r.getMarks(),
                        r.getGrade()
                });
            }
        } catch (Exception e) {
            showError("Error fetching results: " + e.getMessage());
        }
    }

    // ===== ADD RESULT =====
    private void openAddResultDialog() {
        JTextField resultIdField = new JTextField();
        JTextField enrollmentIdField = new JTextField();
        JTextField studentIdField = new JTextField();
        JTextField courseIdField = new JTextField();
        JTextField marksField = new JTextField();
        JTextField gradeField = new JTextField();

        Object[] message = {
                "Result ID:", resultIdField,
                "Enrollment ID:", enrollmentIdField,
                "Student ID:", studentIdField,
                "Course ID:", courseIdField,
                "Marks:", marksField,
                "Grade:", gradeField
        };

        int option = JOptionPane.showConfirmDialog(
                this,
                message,
                "Add Examination Result",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (option == JOptionPane.OK_OPTION) {
            try {
                ExaminationResult r = new ExaminationResult(
                        resultIdField.getText(),
                        enrollmentIdField.getText(),
                        studentIdField.getText(),
                        courseIdField.getText(),
                        Double.parseDouble(marksField.getText()),
                        gradeField.getText()
                );
                resultService.addResult(r);
                refreshTable();
                showInfo("Examination result added successfully!");
            } catch (Exception e) {
                showError("Error adding result: " + e.getMessage());
            }
        }
    }

    // ===== MESSAGE DIALOGS =====
    private void showError(String message) {
        UIManager.put("OptionPane.background", new Color(245, 247, 250));
        UIManager.put("Panel.background", new Color(245, 247, 250));
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void showInfo(String message) {
        UIManager.put("OptionPane.background", new Color(245, 247, 250));
        UIManager.put("Panel.background", new Color(245, 247, 250));
        JOptionPane.showMessageDialog(this, message, "Success", JOptionPane.INFORMATION_MESSAGE);
    }
}