package Patrick.com;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;
import java.util.Optional;

public class StudentPanel extends JPanel {

    private StudentService studentService;
    private JTable table;
    private DefaultTableModel tableModel;

    public StudentPanel(StudentService studentService) {
        this.studentService = studentService;

        // ===== PANEL STYLING =====
        setLayout(new BorderLayout());
        setBackground(new Color(245, 247, 250)); // soft light gray background

        // ===== TITLE =====
        JLabel title = new JLabel("Student Management System", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(new Color(33, 150, 243)); // deep blue header
        title.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        add(title, BorderLayout.NORTH);

        // ===== TABLE =====
        tableModel = new DefaultTableModel(
                new String[]{"ID", "First Name", "Last Name", "DOB", "Major", "Sem", "Year", "Status"}, 0
        );

        table = new JTable(tableModel);
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setSelectionBackground(new Color(144, 202, 249)); // soft sky blue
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

        JButton addBtn = createButton("Add", new Color(76, 175, 80)); // green
        JButton updateBtn = createButton("Update", new Color(255, 193, 7)); // amber
        JButton deleteBtn = createButton("Delete", new Color(244, 67, 54)); // red
        JButton searchBtn = createButton("Search", new Color(255, 152, 0)); // orange
        JButton refreshBtn = createButton("Refresh", new Color(96, 125, 139)); // gray-blue

        buttonPanel.add(addBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(searchBtn);
        buttonPanel.add(refreshBtn);

        add(buttonPanel, BorderLayout.SOUTH);

        // ===== ACTION LISTENERS =====
        addBtn.addActionListener(e -> addStudent());
        updateBtn.addActionListener(e -> updateStudent());
        deleteBtn.addActionListener(e -> deleteStudent());
        searchBtn.addActionListener(e -> searchStudent());
        refreshBtn.addActionListener(e -> refreshTable());

        // initial table load
        refreshTable();
    }

    // ===== BUTTON STYLING =====
    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setForeground(Color.WHITE);
        btn.setBackground(color);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setPreferredSize(new Dimension(120, 38));
        btn.setBorder(BorderFactory.createEmptyBorder());
        return btn;
    }

    // ===== REFRESH TABLE =====
    private void refreshTable() {
        try {
            tableModel.setRowCount(0);
            List<Student> students = studentService.getAllStudents();
            for (Student s : students) {
                tableModel.addRow(new Object[]{
                        s.getStudentId(),
                        s.getFirstName(),
                        s.getLastName(),
                        s.getDateOfBirth(),
                        s.getMajor(),
                        s.getCurrentSemester(),
                        s.getCurrentYear(),
                        s.getAcademicStatus()
                });
            }
        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    // ===== ADD STUDENT =====
    private void addStudent() {
        JTextField id = new JTextField();
        JTextField fname = new JTextField();
        JTextField lname = new JTextField();
        JTextField dob = new JTextField();
        JTextField major = new JTextField();
        JTextField sem = new JTextField();
        JTextField year = new JTextField();
        JTextField status = new JTextField();

        Object[] fields = {
                "ID:", id,
                "First Name:", fname,
                "Last Name:", lname,
                "DOB (YYYY-MM-DD):", dob,
                "Major:", major,
                "Semester:", sem,
                "Year:", year,
                "Status:", status
        };

        int option = JOptionPane.showConfirmDialog(
                this,
                fields,
                "Add Student",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (option == JOptionPane.OK_OPTION) {
            try {
                Student s = new Student(
                        id.getText(),
                        fname.getText(),
                        lname.getText(),
                        java.time.LocalDate.parse(dob.getText()),
                        major.getText(),
                        Integer.parseInt(sem.getText()),
                        Integer.parseInt(year.getText()),
                        status.getText()
                );

                studentService.addStudent(s);
                refreshTable();
                showInfo("Student added successfully!");
            } catch (Exception e) {
                showError(e.getMessage());
            }
        }
    }

    // ===== UPDATE STUDENT =====
    private void updateStudent() {
        int row = table.getSelectedRow();
        if (row == -1) {
            showError("Select a student first!");
            return;
        }

        String id = table.getValueAt(row, 0).toString();

        try {
            Optional<Student> opt = studentService.getStudentById(id);
            if (opt.isEmpty()) return;
            Student s = opt.get();

            JTextField fname = new JTextField(s.getFirstName());
            JTextField lname = new JTextField(s.getLastName());
            JTextField dob = new JTextField(s.getDateOfBirth().toString());
            JTextField major = new JTextField(s.getMajor());
            JTextField sem = new JTextField(String.valueOf(s.getCurrentSemester()));
            JTextField year = new JTextField(String.valueOf(s.getCurrentYear()));
            JTextField status = new JTextField(s.getAcademicStatus());

            Object[] fields = {
                    "First Name:", fname,
                    "Last Name:", lname,
                    "DOB:", dob,
                    "Major:", major,
                    "Semester:", sem,
                    "Year:", year,
                    "Status:", status
            };

            int option = JOptionPane.showConfirmDialog(
                    this,
                    fields,
                    "Update Student",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );

            if (option == JOptionPane.OK_OPTION) {
                Student updated = new Student(
                        id,
                        fname.getText(),
                        lname.getText(),
                        java.time.LocalDate.parse(dob.getText()),
                        major.getText(),
                        Integer.parseInt(sem.getText()),
                        Integer.parseInt(year.getText()),
                        status.getText()
                );

                studentService.updateStudent(updated);
                refreshTable();
                showInfo("Student updated successfully!");
            }

        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    // ===== DELETE STUDENT =====
    private void deleteStudent() {
        int row = table.getSelectedRow();
        if (row == -1) {
            showError("Select a student first!");
            return;
        }

        String id = table.getValueAt(row, 0).toString();
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Delete student " + id + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                studentService.deleteStudent(id);
                refreshTable();
                showInfo("Student deleted successfully!");
            } catch (Exception e) {
                showError(e.getMessage());
            }
        }
    }

    // ===== SEARCH STUDENT =====
    private void searchStudent() {
        String id = JOptionPane.showInputDialog(
                this,
                "Enter Student ID:",
                "Search Student",
                JOptionPane.PLAIN_MESSAGE
        );

        if (id == null || id.isEmpty()) return;

        try {
            Optional<Student> opt = studentService.getStudentById(id);
            tableModel.setRowCount(0);
            if (opt.isPresent()) {
                Student s = opt.get();
                tableModel.addRow(new Object[]{
                        s.getStudentId(),
                        s.getFirstName(),
                        s.getLastName(),
                        s.getDateOfBirth(),
                        s.getMajor(),
                        s.getCurrentSemester(),
                        s.getCurrentYear(),
                        s.getAcademicStatus()
                });
            } else {
                showError("Student not found!");
            }
        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    // ===== MESSAGE DIALOGS WITH THEME =====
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