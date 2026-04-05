package Patrick.com;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class EnrollmentPanel extends JPanel {

    private EnrollmentService enrollmentService;
    private JTable table;
    private DefaultTableModel tableModel;

    public EnrollmentPanel(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(
                new String[]{"Enrollment ID", "Student ID", "Course ID", "Semester", "Year", "Enrollment Date"}, 0
        );
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("Add Enrollment");
        JButton refreshButton = new JButton("Refresh");
        buttonPanel.add(addButton);
        buttonPanel.add(refreshButton);
        add(buttonPanel, BorderLayout.SOUTH);

        refreshTable();

        addButton.addActionListener(e -> openAddEnrollmentDialog());
        refreshButton.addActionListener(e -> refreshTable());
    }

    private void refreshTable() {
        try {
            tableModel.setRowCount(0);
            List<Enrollment> enrollments = enrollmentService.getAllEnrollments();
            for (Enrollment en : enrollments) {
                tableModel.addRow(new Object[]{
                        en.getEnrollmentId(),
                        en.getStudentId(),
                        en.getCourseId(),
                        en.getSemester(),
                        en.getYear(),
                        en.getEnrollmentDate()
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error fetching enrollments: " + e.getMessage());
        }
    }

    private void openAddEnrollmentDialog() {
        JTextField idField = new JTextField();
        JTextField studentField = new JTextField();
        JTextField courseField = new JTextField();
        JTextField semesterField = new JTextField();
        JTextField yearField = new JTextField();

        Object[] message = {
                "Enrollment ID:", idField,
                "Student ID:", studentField,
                "Course ID:", courseField,
                "Semester:", semesterField,
                "Year:", yearField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Add Enrollment", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                Enrollment en = new Enrollment(
                        idField.getText(),
                        studentField.getText(),
                        courseField.getText(),
                        Integer.parseInt(semesterField.getText()),
                        Integer.parseInt(yearField.getText())
                );
                enrollmentService.addEnrollment(en);
                refreshTable();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error adding enrollment: " + e.getMessage());
            }
        }
    }
}