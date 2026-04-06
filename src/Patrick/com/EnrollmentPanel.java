package Patrick.com;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;

public class EnrollmentPanel extends JPanel {

    private EnrollmentService enrollmentService;
    private JTable table;
    private DefaultTableModel tableModel;

    public EnrollmentPanel(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
        setLayout(new BorderLayout());
        setBackground(new Color(245, 247, 250));

        // ===== TITLE =====
        JLabel title = new JLabel("Enrollment Management", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        add(title, BorderLayout.NORTH);

        // ===== TABLE =====
        tableModel = new DefaultTableModel(
                new String[]{"Enrollment ID", "Student ID", "Course ID", "Semester", "Year", "Enrollment Date"}, 0
        );
        table = new JTable(tableModel);
        table.setRowHeight(25);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(new Color(63, 81, 181)); // Indigo header
        header.setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        add(scrollPane, BorderLayout.CENTER);

        // ===== BUTTONS =====
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBackground(new Color(245, 247, 250));

        JButton addButton = createButton("Add Enrollment", new Color(76, 175, 80)); // Green
        JButton refreshButton = createButton("Refresh", new Color(33, 150, 243)); // Blue

        buttonPanel.add(addButton);
        buttonPanel.add(refreshButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // ===== ACTIONS =====
        addButton.addActionListener(e -> openAddEnrollmentDialog());
        refreshButton.addActionListener(e -> refreshTable());

        refreshTable();
    }

    // ===== BUTTON STYLE =====
    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setForeground(Color.WHITE);
        btn.setBackground(color);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setPreferredSize(new Dimension(140, 35));
        btn.setBorder(BorderFactory.createEmptyBorder());
        return btn;
    }

    // ===== REFRESH TABLE =====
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
            showErrorDialog("Error fetching enrollments: " + e.getMessage());
        }
    }

    // ===== ADD ENROLLMENT =====
    private void openAddEnrollmentDialog() {
        JTextField idField = new JTextField();
        JTextField studentField = new JTextField();
        JTextField courseField = new JTextField();
        JTextField semesterField = new JTextField();
        JTextField yearField = new JTextField();

        Object[] fields = {
                "Enrollment ID:", idField,
                "Student ID:", studentField,
                "Course ID:", courseField,
                "Semester:", semesterField,
                "Year:", yearField
        };

        int option = JOptionPane.showConfirmDialog(
                this, fields, "Add Enrollment", JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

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
                showSuccessDialog("Enrollment added successfully!");
            } catch (Exception e) {
                showErrorDialog("Error adding enrollment: " + e.getMessage());
            }
        }
    }

    // ===== SUCCESS DIALOG =====
    private void showSuccessDialog(String message) {
        JLabel label = new JLabel(message);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setForeground(new Color(76, 175, 80)); // Green
        JOptionPane.showMessageDialog(this, label, "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    // ===== ERROR DIALOG =====
    private void showErrorDialog(String message) {
        JLabel label = new JLabel(message);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setForeground(new Color(244, 67, 54)); // Red
        JOptionPane.showMessageDialog(this, label, "Error", JOptionPane.ERROR_MESSAGE);
    }
}