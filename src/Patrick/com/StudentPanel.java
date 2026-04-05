package Patrick.com;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class StudentPanel extends JPanel {

    private StudentService studentService;
    private JTable table;
    private DefaultTableModel tableModel;

    public StudentPanel(StudentService studentService) {
        this.studentService = studentService;
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(
                new String[]{"ID", "First Name", "Last Name", "DOB", "Major", "Semester", "Year", "Status"}, 0
        );
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("Add Student");
        JButton refreshButton = new JButton("Refresh");
        buttonPanel.add(addButton);
        buttonPanel.add(refreshButton);
        add(buttonPanel, BorderLayout.SOUTH);

        // Load table data
        refreshTable();

        // Button actions
        refreshButton.addActionListener(e -> refreshTable());
        addButton.addActionListener(e -> openAddStudentDialog());
    }

    private void refreshTable() {
        try {
            tableModel.setRowCount(0);
            List<Student> students = studentService.getAllStudents();
            for (Student s : students) {
                tableModel.addRow(new Object[]{
                        s.getStudentId(), s.getFirstName(), s.getLastName(),
                        s.getDateOfBirth(), s.getMajor(), s.getCurrentSemester(),
                        s.getCurrentYear(), s.getStatus()
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error fetching students: " + e.getMessage());
        }
    }

    private void openAddStudentDialog() {
        JTextField idField = new JTextField();
        JTextField firstNameField = new JTextField();
        JTextField lastNameField = new JTextField();
        JTextField dobField = new JTextField();
        JTextField majorField = new JTextField();
        JTextField semesterField = new JTextField();
        JTextField yearField = new JTextField();
        JTextField statusField = new JTextField();

        Object[] message = {
                "Student ID:", idField,
                "First Name:", firstNameField,
                "Last Name:", lastNameField,
                "DOB (YYYY-MM-DD):", dobField,
                "Major:", majorField,
                "Semester:", semesterField,
                "Year:", yearField,
                "Status:", statusField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Add Student", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                Student s = new Student(
                        idField.getText(),
                        firstNameField.getText(),
                        lastNameField.getText(),
                        java.time.LocalDate.parse(dobField.getText()),
                        majorField.getText(),
                        Integer.parseInt(semesterField.getText()),
                        Integer.parseInt(yearField.getText()),
                        statusField.getText()
                );
                studentService.addStudent(s);
                refreshTable();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error adding student: " + e.getMessage());
            }
        }
    }
}