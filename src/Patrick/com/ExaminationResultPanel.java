package Patrick.com;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ExaminationResultPanel extends JPanel {

    private ExaminationResultService resultService;
    private JTable table;
    private DefaultTableModel tableModel;

    public ExaminationResultPanel(ExaminationResultService resultService) {
        this.resultService = resultService;
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(
                new String[]{"Result ID", "Enrollment ID", "Student ID", "Course ID", "Marks", "Grade"}, 0
        );
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("Add Result");
        JButton refreshButton = new JButton("Refresh");
        buttonPanel.add(addButton);
        buttonPanel.add(refreshButton);
        add(buttonPanel, BorderLayout.SOUTH);

        refreshTable();

        addButton.addActionListener(e -> openAddResultDialog());
        refreshButton.addActionListener(e -> refreshTable());
    }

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
            JOptionPane.showMessageDialog(this, "Error fetching results: " + e.getMessage());
        }
    }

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

        int option = JOptionPane.showConfirmDialog(this, message, "Add Examination Result", JOptionPane.OK_CANCEL_OPTION);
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
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error adding result: " + e.getMessage());
            }
        }
    }
}